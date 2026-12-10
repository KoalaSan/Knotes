package com.opennotes.notes.presentation.util

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import androidx.core.content.FileProvider
import java.io.File
import java.io.OutputStream

private val IMAGE_REF = Regex("^!\\(([^)]+)\\)")

private fun contentImageFiles(context: Context, content: String): List<File> =
    IMAGE_REF.findAll(content)
        .mapNotNull { match ->
            File(context.filesDir, match.groupValues[1]).takeIf { it.exists() }
        }
        .distinct()
        .toList()

/** Builds a Sharesheet intent with the note text and all attached images. */
fun buildShareIntent(context: Context, title: String, content: String): Intent {
    val text = if (title.isBlank()) content else "$title\n\n$content"
    val images = contentImageFiles(context, content)
        .map { FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", it) }

    val send = Intent(Intent.ACTION_SEND).apply {
        type = if (images.isEmpty()) "text/plain" else "*/*"
        putExtra(Intent.EXTRA_TITLE, title)
        putExtra(Intent.EXTRA_TEXT, text)
    }
    if (images.isNotEmpty()) {
        send.putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(images))
        send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    return Intent.createChooser(send, "Compartir nota")
}

fun exportNoteToText(context: Context, title: String, content: String, uri: Uri) {
    val text = if (title.isBlank()) content else "$title\n\n$content"
    context.contentResolver.openOutputStream(uri)?.use { out ->
        out.write(text.toByteArray(Charsets.UTF_8))
    }
}

fun exportNoteToPdf(context: Context, title: String, content: String, uri: Uri) {
    val out = context.contentResolver.openOutputStream(uri) ?: return
    val document = PdfDocument()
    val writer = PdfWriter(document, out)
    try {
        writer.write(title, content, contentImageFiles(context, content))
    } finally {
        document.close()
    }
}

fun exportNoteToImage(context: Context, title: String, content: String, uri: Uri) {
    val width = 1080
    val height = 2400
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)
    val background = Paint().apply { color = Color.WHITE; style = Paint.Style.FILL }
    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), background)

    val textPaint = Paint().apply {
        color = Color.BLACK
        textSize = 40f
        typeface = Typeface.DEFAULT
        isAntiAlias = true
    }
    val titlePaint = textPaint.apply {
        textSize = 64f
        typeface = Typeface.DEFAULT_BOLD
    }
    val images = contentImageFiles(context, content)
    val textContent = content.lines()
        .filter { !it.trim().startsWith("!(") }
        .joinToString("\n")

    var y = 100f
    y = drawWrapped(canvas, if (title.isBlank()) textContent else title, 80f, y, width - 160f, titlePaint) + 60f
    y = drawWrapped(canvas, textContent, 80f, y, width - 160f, textPaint) + 40f

    for (file in images) {
        val bitmap = BitmapFactory.decodeFile(file.absolutePath) ?: continue
        val scale = (width - 160f) / bitmap.width
        val dst = android.graphics.Rect(
            80,
            y.toInt(),
            (80 + bitmap.width * scale).toInt(),
            (y + bitmap.height * scale).toInt(),
        )
        canvas.drawBitmap(bitmap, null, dst, textPaint)
        y += bitmap.height * scale + 40f
    }

    context.contentResolver.openOutputStream(uri)?.use { out ->
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
    }
    bitmap.recycle()
}

private class PdfWriter(
    private val document: PdfDocument,
    private val out: OutputStream,
) {
    private val pageWidth = 595f
    private val pageHeight = 842f
    private var page = document.startPage(
        PdfDocument.PageInfo.Builder(pageWidth.toInt(), pageHeight.toInt(), 1).create(),
    )
    private var canvas = page.canvas
    private var y = 56f

    private val bodyPaint = Paint().apply {
        color = Color.BLACK
        textSize = 14f
        typeface = Typeface.DEFAULT
        isAntiAlias = true
    }
    private val titlePaint = bodyPaint.apply {
        textSize = 24f
        typeface = Typeface.DEFAULT_BOLD
    }

    fun write(title: String, content: String, images: List<File>) {
        text(if (title.isBlank()) content else title, titlePaint, 30f, 34f)
        val textContent = content.lines()
            .filter { !it.trim().startsWith("!(") }
            .joinToString("\n")
        text(textContent, bodyPaint, 14f, 20f)
        images.forEach(::image)
        document.finishPage(page)
        document.writeTo(out)
        document.close()
    }

    private fun text(text: String, paint: Paint, size: Float, lineHeight: Float) {
        paint.textSize = size
        val lines = text.lineSequence().flatMap { line -> wrap(line, paint, pageWidth - 80f) }.toList()
        if (lines.isEmpty()) return
        if (y + lines.size * lineHeight > pageHeight - 48f) newPage()
        lines.forEach { line ->
            canvas.drawText(line, 40f, y, paint)
            y += lineHeight
        }
        y += 10f
    }

    private fun image(file: File) {
        val bitmap = BitmapFactory.decodeFile(file.absolutePath) ?: return
        val maxWidth = pageWidth - 80f
        val scale = maxWidth / bitmap.width
        val height = bitmap.height * scale
        if (y + height + 16f > pageHeight - 48f) newPage()
        canvas.drawBitmap(bitmap, 40f, y, null)
        y += height + 16f
    }

    private fun newPage() {
        document.finishPage(page)
        page = document.startPage(
            PdfDocument.PageInfo.Builder(pageWidth.toInt(), pageHeight.toInt(), 1).create(),
        )
        canvas = page.canvas
        y = 56f
    }

    private fun wrap(line: String, paint: Paint, maxWidth: Float): List<String> {
        if (line.isEmpty()) return listOf("")
        val words = line.split(' ')
        val result = mutableListOf<String>()
        var current = ""
        for (word in words) {
            val candidate = if (current.isEmpty()) word else "$current $word"
            if (paint.measureText(candidate) <= maxWidth || current.isEmpty()) {
                current = candidate
            } else {
                result.add(current)
                current = word
            }
        }
        if (current.isNotEmpty()) result.add(current)
        return result
    }
}

private fun drawWrapped(
    canvas: Canvas,
    text: String,
    x: Float,
    yStart: Float,
    maxWidth: Float,
    paint: Paint,
): Float {
    paint.textSize = if (paint.textSize > 50f) 64f else 40f
    val lineHeight = paint.textSize * 1.35f
    var y = yStart
    for (line in text.lineSequence()) {
        for (part in wrapLine(line, paint, maxWidth)) {
            if (y > 2300f) return y
            canvas.drawText(part, x, y, paint)
            y += lineHeight
        }
    }
    return y
}

private fun wrapLine(line: String, paint: Paint, maxWidth: Float): List<String> {
    if (line.isEmpty()) return listOf("")
    val words = line.split(' ')
    val result = mutableListOf<String>()
    var current = ""
    for (word in words) {
        val candidate = if (current.isEmpty()) word else "$current $word"
        if (paint.measureText(candidate) <= maxWidth || current.isEmpty()) {
            current = candidate
        } else {
            result.add(current)
            current = word
        }
    }
    if (current.isNotEmpty()) result.add(current)
    return result
}