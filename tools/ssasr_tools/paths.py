"""Well-known locations. Everything is derived from the repository root."""
from __future__ import annotations

from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]

ORIG = ROOT / "orig"
ORIG_JAD = ORIG / "jad"
TOOLS = ROOT / "tools"
TOOLS_BIN = TOOLS / "bin"
TOOLS_LOCK = TOOLS / "tools.lock.json"
WORK = ROOT / "work"
EXTRACTED = WORK / "extracted"
UNIQ = WORK / "uniq"
DECOMP = WORK / "decomp"
MAPPINGS = ROOT / "mappings"
DOCS = ROOT / "docs"
ORIG_HASHES = ROOT / "orig.sha256"


def list_builds():
    """Names (without extension) of every JAR in orig/, sorted."""
    return sorted(p.stem for p in ORIG.glob("*.jar"))


def jar_path(build: str) -> Path:
    return ORIG / (build + ".jar")


def jad_path(build: str) -> Path:
    return ORIG_JAD / (build + ".jad")
