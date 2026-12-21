#!/usr/bin/env python3
"""SSASR J2ME decompilation toolkit entry point. Run `python ssasr.py --help`."""
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent / "tools"))

from ssasr_tools.cli import main  # noqa: E402

if __name__ == "__main__":
    sys.exit(main())
