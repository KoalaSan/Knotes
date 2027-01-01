/* SPDX-License-Identifier: Apache-2.0 — original shared application updater. */
package es.koalasan.suite.update

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

/** Public GitHub Releases only. No account, telemetry or access to personal content. */
object SuiteUpdates {
    private const val REPO = "KoalaSan/Knotes"
    private const val PACKAGE = "es.koalasan.knotes"
    private const val APK_LIMIT = 256L * 1024L * 1024L
    private val busy = java.util.Collections.newSetFromMap(ConcurrentHashMap<String, Boolean>())
    private val safeTag = Regex("v[0-9]+(?:\\.[0-9]+){1,3}")
    private val safeAsset = Regex("[A-Za-z0-9._-]+\\.apk")
    private val hex = Regex("[0-9a-f]{64}")
    private val hosts = setOf("api.github.com", "github.com", "release-assets.githubusercontent.com", "objects.githubusercontent.com")

    private data class Update(val version: Long, val name: String, val url: URL, val sha: String, val size: Long)
    private fun spanish(): Boolean = Locale.getDefault().language == "es"
    private fun txt(es: String, en: String): String = if (spanish()) es else en

    /** Deliberately manual-only: an offline notes app must never contact GitHub on startup. */
    @JvmStatic fun checkNow(a: Activity, canInstall: () -> Boolean) {
        if (!canInstall()) return
        if (a.packageName != PACKAGE) {
            message(a, txt("Versión de pruebas", "Development build"),
                txt("Las actualizaciones estables solo se instalan en Knotes GitHub.", "Stable updates can only be installed in Knotes GitHub."))
            return
        }
        if (!busy.add(a.packageName)) return
        Thread({
            try {
                val current = installed(a)
                val update = resolve(REPO, a.packageName, version(current))
                if (update == null) {
                    ui(a) { if (canInstall()) message(a, txt("Sin actualizaciones", "No updates"), txt("No hay una versión más reciente disponible para esta instalación.", "No newer version is available for this installation.")) }
                } else {
                    ui(a) {
                        if (!canInstall()) return@ui
                        AlertDialog.Builder(a).setTitle(txt("Nueva actualización", "Update available"))
                            .setMessage(txt("Versión ${update.name}. Descárgala e instálala sin salir de la aplicación.", "Version ${update.name}. Download and install it without opening GitHub."))
                            .setNegativeButton(txt("Más tarde", "Later"), null)
                            .setPositiveButton(txt("Descargar", "Download")) { _, _ -> if (canInstall()) download(a, update, canInstall) }
                            .show()
                    }
                }
            } catch (_: Exception) {
                ui(a) { if (canInstall()) message(a, txt("No se pudo comprobar", "Update check failed"), txt("Comprueba tu conexión e inténtalo de nuevo. No se ha modificado la aplicación.", "Check your connection and try again. Your application was not changed.")) }
            } finally { busy.remove(a.packageName) }
        }, "suite-update-check").start()
    }

    internal fun validUrl(url: URL): Boolean = url.protocol == "https" && url.userInfo == null && (url.port == -1 || url.port == 443) && url.host.lowercase(Locale.ROOT) in hosts
    private fun open(url: URL): HttpURLConnection {
        var next = url
        repeat(6) {
            require(validUrl(next))
            val c = next.openConnection() as HttpURLConnection
            c.instanceFollowRedirects = false
            c.connectTimeout = 12_000
            c.readTimeout = 30_000
            c.setRequestProperty("User-Agent", "KoalaSan-Android-Updater")
            val status = c.responseCode
            if (status in setOf(301, 302, 303, 307, 308)) {
                val location = c.getHeaderField("Location") ?: error("Missing redirect")
                c.disconnect()
                next = URL(next, location)
            } else return c
        }
        error("Too many redirects")
    }

    private fun readJson(url: URL, max: Int, missingAllowed: Boolean = false): JSONObject? {
        val c = open(url)
        try {
            if (missingAllowed && c.responseCode == 404) return null
            require(c.responseCode == 200)
            val bytes = c.inputStream.use { input ->
                val out = java.io.ByteArrayOutputStream()
                val buffer = ByteArray(8192)
                var n: Int
                while (input.read(buffer).also { n = it } != -1) {
                    require(out.size() + n <= max)
                    out.write(buffer, 0, n)
                }
                out.toByteArray()
            }
            return JSONObject(String(bytes, Charsets.UTF_8))
        } finally { c.disconnect() }
    }

    private fun resolve(repo: String, pkg: String, installedVersion: Long): Update? {
        val release = readJson(URL("https://api.github.com/repos/$repo/releases/latest"), 1024 * 1024, true) ?: return null
        if (release.optBoolean("draft") || release.optBoolean("prerelease")) return null
        val tag = release.getString("tag_name")
        require(safeTag.matches(tag))
        val assets = release.getJSONArray("assets")
        val all = (0 until assets.length()).map { assets.getJSONObject(it) }
        val manifest = all.singleOrNull { it.optString("name") == "update.json" && it.optString("state") == "uploaded" } ?: return null
        val base = "https://github.com/$repo/releases/download/$tag/"
        require(manifest.getString("browser_download_url") == base + "update.json")
        val metadata = readJson(URL(base + "update.json"), 64 * 1024) ?: return null
        if (metadata.getString("packageName") != pkg) return null
        val newVersion = metadata.getLong("versionCode")
        if (newVersion <= installedVersion) return null
        val versionName = metadata.getString("versionName")
        require(versionName.length in 1..64 && versionName.none(Char::isISOControl) && tag == "v$versionName")
        val apk = metadata.getString("apkName")
        require(safeAsset.matches(apk))
        val digest = metadata.getString("sha256").lowercase(Locale.ROOT)
        require(hex.matches(digest))
        val asset = all.single { it.getString("name") == apk && it.optString("state") == "uploaded" }
        require(asset.getString("browser_download_url") == base + apk)
        val apiDigest = asset.optString("digest")
        if (apiDigest.isNotBlank() && apiDigest != "null") require(apiDigest == "sha256:$digest")
        val size = asset.getLong("size")
        require(size in 1..APK_LIMIT)
        return Update(newVersion, versionName, URL(base + apk), digest, size)
    }

    private fun download(a: Activity, update: Update, canInstall: () -> Boolean) {
        if (!busy.add(a.packageName)) return
        val progress = AlertDialog.Builder(a).setTitle(txt("Descargando actualización", "Downloading update"))
            .setMessage(txt("Verificando la descarga y su firma…", "Verifying download and signature…")).setCancelable(false).create()
        progress.show()
        Thread({
            val directory = File(a.cacheDir, "suite-updates").apply { mkdirs() }
            val apk = File(directory, "update-${update.version}.apk")
            val pending = File(directory, "update-${update.version}.part")
            try {
                if (!apk.isFile || apk.length() != update.size || sha(apk) != update.sha) {
                    apk.delete(); pending.delete()
                    val c = open(update.url)
                    try {
                        require(c.responseCode == 200)
                        c.inputStream.use { input -> pending.outputStream().use { out ->
                            val buffer = ByteArray(64 * 1024)
                            var total = 0L
                            var n: Int
                            while (input.read(buffer).also { n = it } != -1) {
                                total += n; require(total <= update.size && total <= APK_LIMIT)
                                out.write(buffer, 0, n)
                            }
                            require(total == update.size)
                        } }
                    } finally { c.disconnect() }
                    require(sha(pending) == update.sha)
                    require(pending.renameTo(apk))
                }
                verify(a, apk, update.version)
                ui(a) {
                    progress.dismiss()
                    if (!canInstall()) return@ui
                    AlertDialog.Builder(a).setTitle(txt("Actualización verificada", "Update verified"))
                        .setMessage(txt("El paquete, versión y firma coinciden. Android te pedirá confirmar la instalación.", "The package, version and signer match. Android will ask you to confirm installation."))
                        .setNegativeButton(txt("Cancelar", "Cancel"), null)
                        .setPositiveButton(txt("Instalar", "Install")) { _, _ -> if (canInstall()) install(a, apk) }.show()
                }
            } catch (_: Exception) {
                pending.delete(); apk.delete()
                ui(a) { progress.dismiss(); if (canInstall()) message(a, txt("Actualización rechazada", "Update rejected"), txt("La descarga no pudo verificarse. La aplicación instalada permanece intacta.", "The download could not be verified. Your installed app remains unchanged.")) }
            } finally { busy.remove(a.packageName) }
        }, "suite-update-download").start()
    }

    @Suppress("DEPRECATION") private fun installed(a: Activity): PackageInfo = a.packageManager.getPackageInfo(a.packageName, signingFlag())
    @Suppress("DEPRECATION") private fun signingFlag(): Int = if (Build.VERSION.SDK_INT >= 28) PackageManager.GET_SIGNING_CERTIFICATES else PackageManager.GET_SIGNATURES
    @Suppress("DEPRECATION") private fun version(p: PackageInfo): Long = if (Build.VERSION.SDK_INT >= 28) p.longVersionCode else p.versionCode.toLong()
    @Suppress("DEPRECATION") private fun signerSet(info: PackageInfo): Set<String> =
        (if (Build.VERSION.SDK_INT >= 28) info.signingInfo?.apkContentsSigners else info.signatures)
            ?.map { hexString(MessageDigest.getInstance("SHA-256").digest(it.toByteArray())) }?.toSet().orEmpty()
    @Suppress("DEPRECATION") private fun verify(a: Activity, apk: File, expectedVersion: Long) {
        val current = installed(a)
        val archive = a.packageManager.getPackageArchiveInfo(apk.absolutePath, signingFlag()) ?: error("Invalid APK")
        require(matchesIdentity(
            a.packageName, version(current), signerSet(current),
            archive.packageName, version(archive), signerSet(archive), expectedVersion,
        ))
    }
    internal fun matchesIdentity(
        currentPackage: String, currentVersion: Long, currentSigners: Set<String>,
        candidatePackage: String, candidateVersion: Long, candidateSigners: Set<String>,
        expectedVersion: Long,
    ): Boolean = currentPackage == PACKAGE &&
        candidatePackage == currentPackage &&
        candidateVersion == expectedVersion && expectedVersion > currentVersion &&
        currentSigners.isNotEmpty() && candidateSigners == currentSigners

    private fun sha(file: File): String {
        val md = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { stream ->
            val buffer = ByteArray(64 * 1024)
            var n: Int
            while (stream.read(buffer).also { n = it } != -1) md.update(buffer, 0, n)
        }
        return hexString(md.digest())
    }
    private fun hexString(bytes: ByteArray): String = bytes.joinToString("") { "%02x".format(it.toInt() and 0xff) }

    private fun install(a: Activity, apk: File) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && !a.packageManager.canRequestPackageInstalls()) {
                AlertDialog.Builder(a).setTitle(txt("Permitir la instalación", "Allow installation"))
                    .setMessage(txt("Autoriza a esta aplicación a instalar actualizaciones. Después vuelve a Buscar actualizaciones y toca Instalar.", "Allow this app to install updates, then return to Check for updates and tap Install."))
                    .setNegativeButton(txt("Cancelar", "Cancel"), null)
                    .setPositiveButton(txt("Abrir ajustes", "Open settings")) { _, _ ->
                        a.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${a.packageName}")))
                    }.show()
                return
            }
            val uri = FileProvider.getUriForFile(a, "${a.packageName}.suiteupdates", apk)
            a.startActivity(Intent(Intent.ACTION_VIEW).setDataAndType(uri, "application/vnd.android.package-archive").addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION))
        } catch (_: Exception) { message(a, txt("No se pudo abrir el instalador", "Installer could not open"), txt("Vuelve a intentarlo desde los ajustes.", "Try again from settings.")) }
    }
    private fun ui(a: Activity, action: () -> Unit) = a.runOnUiThread { if (!a.isFinishing && !a.isDestroyed) action() }
    private fun message(a: Activity, title: String, content: String) = AlertDialog.Builder(a).setTitle(title).setMessage(content).setPositiveButton(android.R.string.ok, null).show()
}
