"""Minimal, dependency-free Java class file reader.

Only what the project needs: constant pool, class/field/method headers and the
size of each method's bytecode. It handles old (major version 45) class files
as produced for CLDC/MIDP.
"""
from __future__ import annotations

import struct
from dataclasses import dataclass, field
from typing import Dict, List, Optional, Set, Tuple

ACC_PUBLIC = 0x0001
ACC_PRIVATE = 0x0002
ACC_PROTECTED = 0x0004
ACC_STATIC = 0x0008
ACC_FINAL = 0x0010
ACC_INTERFACE = 0x0200
ACC_ABSTRACT = 0x0400


@dataclass
class Member:
    name: str
    desc: str
    access: int
    code_length: int = -1  # -1 for fields and abstract/native methods


@dataclass
class ClassInfo:
    name: str
    super_name: Optional[str]
    interfaces: List[str]
    access: int
    major: int
    minor: int
    fields: List[Member] = field(default_factory=list)
    methods: List[Member] = field(default_factory=list)
    strings: Set[str] = field(default_factory=set)       # CONSTANT_String values
    class_refs: Set[str] = field(default_factory=set)    # CONSTANT_Class names
    size: int = 0

    @property
    def is_interface(self) -> bool:
        return bool(self.access & ACC_INTERFACE)

    @property
    def is_abstract(self) -> bool:
        return bool(self.access & ACC_ABSTRACT)


def _utf8(raw: bytes) -> str:
    # Class files use "modified UTF-8"; fall back gracefully for odd bytes.
    try:
        return raw.decode("utf-8")
    except UnicodeDecodeError:
        return raw.decode("latin-1")


def parse(data: bytes) -> ClassInfo:
    if data[:4] != b"\xca\xfe\xba\xbe":
        raise ValueError("not a class file")
    minor, major, cp_count = struct.unpack(">HHH", data[4:10])
    pos = 10
    utf: Dict[int, str] = {}
    cls_idx: Dict[int, int] = {}
    str_idx: List[int] = []
    i = 1
    while i < cp_count:
        tag = data[pos]
        if tag == 1:
            (ln,) = struct.unpack(">H", data[pos + 1:pos + 3])
            utf[i] = _utf8(data[pos + 3:pos + 3 + ln])
            pos += 3 + ln
        elif tag in (3, 4):
            pos += 5
        elif tag in (5, 6):
            pos += 9
            i += 1  # long/double take two slots
        elif tag == 7:
            (n,) = struct.unpack(">H", data[pos + 1:pos + 3])
            cls_idx[i] = n
            pos += 3
        elif tag == 8:
            (n,) = struct.unpack(">H", data[pos + 1:pos + 3])
            str_idx.append(n)
            pos += 3
        elif tag in (9, 10, 11, 12):
            pos += 5
        elif tag == 15:
            pos += 4
        elif tag in (16,):
            pos += 3
        elif tag in (17, 18):
            pos += 5
        else:
            raise ValueError("unknown constant pool tag %d" % tag)
        i += 1

    access, this_i, super_i, n_if = struct.unpack(">HHHH", data[pos:pos + 8])
    pos += 8
    interfaces = []
    for _ in range(n_if):
        (k,) = struct.unpack(">H", data[pos:pos + 2])
        pos += 2
        interfaces.append(utf[cls_idx[k]])

    def read_members(pos: int, with_code: bool) -> Tuple[List[Member], int]:
        (count,) = struct.unpack(">H", data[pos:pos + 2])
        pos += 2
        out = []
        for _ in range(count):
            acc, ni, di, ac = struct.unpack(">HHHH", data[pos:pos + 8])
            pos += 8
            code_len = -1
            for _ in range(ac):
                an, al = struct.unpack(">HI", data[pos:pos + 6])
                if with_code and utf.get(an) == "Code":
                    (code_len,) = struct.unpack(">I", data[pos + 6 + 4:pos + 6 + 8])
                pos += 6 + al
            out.append(Member(utf[ni], utf[di], acc, code_len))
        return out, pos

    fields, pos = read_members(pos, False)
    methods, pos = read_members(pos, True)

    info = ClassInfo(
        name=utf[cls_idx[this_i]],
        super_name=utf[cls_idx[super_i]] if super_i else None,
        interfaces=interfaces,
        access=access,
        major=major,
        minor=minor,
        fields=fields,
        methods=methods,
        strings={utf[n] for n in str_idx if n in utf},
        class_refs={utf[n] for n in cls_idx.values() if n in utf},
        size=len(data),
    )
    return info


def strip_class_attributes(data: bytes, drop=("InnerClasses", "EnclosingMethod")) -> bytes:
    """Return the class file without the named *class-level* attributes.

    ProGuard-obfuscated classes keep `InnerClasses` entries whose names no
    longer follow the Outer$Inner convention. Decompilers then nest or
    mis-reference those classes, so we remove the attributes.
    """
    minor, major, cp_count = struct.unpack(">HHH", data[4:10])
    pos = 10
    utf: Dict[int, str] = {}
    i = 1
    while i < cp_count:
        tag = data[pos]
        if tag == 1:
            (ln,) = struct.unpack(">H", data[pos + 1:pos + 3])
            utf[i] = _utf8(data[pos + 3:pos + 3 + ln])
            pos += 3 + ln
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            pos += 5
        elif tag in (5, 6):
            pos += 9
            i += 1
        elif tag in (7, 8, 16):
            pos += 3
        elif tag == 15:
            pos += 4
        else:
            raise ValueError("unknown constant pool tag %d" % tag)
        i += 1
    pos += 6  # access, this, super
    (n_if,) = struct.unpack(">H", data[pos:pos + 2])
    pos += 2 + 2 * n_if
    for _ in range(2):  # fields, methods
        (count,) = struct.unpack(">H", data[pos:pos + 2])
        pos += 2
        for _ in range(count):
            (ac,) = struct.unpack(">H", data[pos + 6:pos + 8])
            pos += 8
            for _ in range(ac):
                (al,) = struct.unpack(">I", data[pos + 2:pos + 6])
                pos += 6 + al
    count_pos = pos
    (ac,) = struct.unpack(">H", data[pos:pos + 2])
    pos += 2
    kept = []
    for _ in range(ac):
        (ni,) = struct.unpack(">H", data[pos:pos + 2])
        (al,) = struct.unpack(">I", data[pos + 2:pos + 6])
        end = pos + 6 + al
        if utf.get(ni) not in drop:
            kept.append(data[pos:end])
        pos = end
    return data[:count_pos] + struct.pack(">H", len(kept)) + b"".join(kept) + data[pos:]
