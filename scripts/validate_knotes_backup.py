#!/usr/bin/env python3
"""Read-only validator for a locally exported Knotes ZIP. No notes or paths are logged."""
import argparse
import hashlib
import json
from pathlib import Path, PurePosixPath
import zipfile

MAX_JSON = 64 * 1024 * 1024
MAX_IMAGE = 32 * 1024 * 1024
MAX_TOTAL = 512 * 1024 * 1024


def validate(source):
    digest = hashlib.sha256()
    with source.open("rb") as f:
        for chunk in iter(lambda: f.read(1024 * 1024), b""):
            digest.update(chunk)
    with zipfile.ZipFile(source) as z:
        entries = z.infolist()
        if len(entries) > 10_000:
            raise ValueError("Too many archive entries")
        seen = set()
        total = images = 0
        for e in entries:
            parts = PurePosixPath(e.filename).parts
            if (e.filename in seen or "\\" in e.filename or ".." in parts or
                    e.filename.startswith("/") or e.flag_bits & 1):
                raise ValueError("Unsafe, duplicate or encrypted archive entry")
            seen.add(e.filename)
            if e.is_dir():
                if e.filename != "images/":
                    raise ValueError("Unexpected directory")
                continue
            if e.filename == "notes.json":
                limit = MAX_JSON
            elif len(parts) == 2 and parts[0] == "images":
                images += 1
                limit = MAX_IMAGE
            else:
                raise ValueError("Unexpected backup file")
            total += e.file_size
            if e.file_size > limit or total > MAX_TOTAL:
                raise ValueError("Backup exceeds safe validation limits")
        if "notes.json" not in seen:
            raise ValueError("Missing notes.json")
        # CRC verification without extracting paths; bounded by validated sizes.
        if z.testzip() is not None:
            raise ValueError("Corrupt archive content")
        notes = json.loads(z.read("notes.json"))
        if not isinstance(notes, list):
            raise ValueError("Expected a JSON array")
        for i, n in enumerate(notes, 1):
            if (not isinstance(n, dict) or not isinstance(n.get("title"), str) or
                    not isinstance(n.get("content"), str) or
                    type(n.get("createdAt")) is not int or type(n.get("updatedAt")) is not int):
                raise ValueError(f"Invalid note schema at position {i}")
        return {"sha256": digest.hexdigest(), "notes": len(notes), "images": images,
                "pinnedNotes": sum(n.get("isPinned") is True for n in notes),
                "notesWithReminders": sum(n.get("reminderTime") is not None for n in notes),
                "valid": True}


if __name__ == "__main__":
    p = argparse.ArgumentParser(description=__doc__)
    p.add_argument("backup", type=Path)
    args = p.parse_args()
    print(json.dumps(validate(args.backup), indent=2))
