#!/usr/bin/env python3
"""Offline, non-destructive Knotes ZIP -> Notelva JSON conversion.

Original archive is never modified or extracted. Only text, timestamps and
pin status are transferable; preserve the original ZIP and images.
"""
import argparse
import json
from pathlib import Path
import zipfile

MAX_JSON = 64 * 1024 * 1024


def convert(source: Path, destination: Path) -> dict:
    if source.resolve() == destination.resolve():
        raise ValueError("Choose a different destination")
    if destination.exists():
        raise FileExistsError("Destination already exists; choose a new name")
    with zipfile.ZipFile(source) as archive:
        entries = [x for x in archive.infolist() if x.filename == "notes.json"]
        if len(entries) != 1 or entries[0].file_size > MAX_JSON:
            raise ValueError("Expected exactly one notes.json up to 64 MiB")
        with archive.open(entries[0]) as stream:
            raw = stream.read(MAX_JSON + 1)
        if len(raw) > MAX_JSON:
            raise ValueError("Backup JSON exceeds 64 MiB")
        notes = json.loads(raw)
        image_count = sum(x.filename.startswith("images/") and not x.is_dir() for x in archive.infolist())
    if not isinstance(notes, list):
        raise ValueError("Knotes backup must contain an array of notes")
    converted = []
    report = {"notes": len(notes), "imagesKeptInOriginalZip": image_count, "notesWithReminderNotTransferred": 0,
              "notesWithColorNotTransferred": 0}
    for index, note in enumerate(notes, 1):
        if not isinstance(note, dict):
            raise ValueError(f"Invalid note at position {index}")
        title, content = note.get("title"), note.get("content")
        if not isinstance(title, str) or not isinstance(content, str):
            raise ValueError(f"Invalid note text at position {index}")
        created, updated = note.get("createdAt"), note.get("updatedAt")
        if type(created) is not int or type(updated) is not int or min(created, updated) < 0:
            raise ValueError(f"Invalid timestamps at position {index}")
        pinned = note.get("isPinned", False)
        if type(pinned) is not bool:
            raise ValueError(f"Invalid pin value at position {index}")
        report["notesWithReminderNotTransferred"] += int(any(note.get(k) is not None for k in ("reminderTime", "repeatInterval", "repeatUnit")))
        report["notesWithColorNotTransferred"] += int(note.get("color") is not None)
        converted.append({"id": index, "title": title, "content": content, "createdAt": created,
                          "updatedAt": updated, "isPinned": pinned, "lifecycle": "Active"})
    result = {"format": "hikki-backup", "version": 1, "notes": converted}
    # Notelva merge mode will not clear its current notes.
    # Exclusive creation prevents accidental replacement of any existing export.
    with destination.open("x", encoding="utf-8") as file:
        json.dump(result, file, ensure_ascii=False, indent=2)
        file.write("\n")
    return report


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("source", type=Path, help="Original Knotes backup ZIP")
    parser.add_argument("destination", type=Path, help="New .json file for Notelva (does not exist)")
    args = parser.parse_args()
    print(json.dumps(convert(args.source, args.destination), indent=2))
    print("Use Notelva merge, not replace. Check text/photos; keep the original ZIP. No notes or images were uploaded.")
