"""Static checks on actual built APKs. No signing material or publication."""
from pathlib import Path
import subprocess
import sys

aapt, apksigner = sys.argv[1:]
def run(*args):
    return subprocess.check_output(args, text=True)
def find(variant, mode):
    files = list(Path(f"app/build/outputs/apk/{variant}/{mode}").glob("*.apk"))
    assert len(files) == 1, (variant, mode, files)
    return str(files[0])
def inspect(apk, package, github, debug):
    badging = run(aapt, "dump", "badging", apk)
    assert f"package: name='{package}' versionCode='20' versionName='0.1.4'" in badging
    assert ("application-debuggable" in badging) == debug
    perms = run(aapt, "dump", "permissions", apk)
    assert ("android.permission.REQUEST_INSTALL_PACKAGES" in perms) == github
    if github:
        assert "android.permission.INTERNET" in perms
    xml = run(aapt, "dump", "xmltree", apk, "--file", "AndroidManifest.xml")
    assert (f"{package}.suiteupdates" in xml) == github
    assert any('android:scheme' in line and f'="{package}"' in line for line in xml.splitlines()), "Expected package-scoped deep link"
    print(f"{package}: version 20, debug={debug}, GitHub provider and permissions={github}")
inspect(find("fdroid", "debug"), "es.koalasan.knotes.debug", False, True)
inspect(find("playStore", "debug"), "com.opennotes.play.debug", False, True)
apk = find("fdroid", "release")
inspect(apk, "es.koalasan.knotes", True, False)
assert subprocess.run([apksigner, "verify", apk], capture_output=True).returncode != 0, "Expected unsigned production APK"
print("Unsigned production build validated")
