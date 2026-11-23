"""Independent SDL frame checker (verifiable facts only).

No parameter decoding, no upstream imports.
"""
from __future__ import annotations

import sys


def checksum(bytes_in: bytes) -> int:
    """Two's-complement 8-bit checksum: sum of all frame bytes is 0 mod 256."""
    return (-sum(bytes_in) & 0xFF)


def build_request(header: int, payload: bytes = b"") -> bytes:
    """Build [header, length, payload..., checksum]."""
    length = 3 + len(payload)
    head = bytes([header & 0xFF, length & 0xFF]) + payload
    return head + bytes([checksum(head)])


def is_valid(frame: bytes) -> bool:
    if len(frame) < 3:
        return False
    if (frame[1] & 0xFF) != len(frame):
        return False
    return sum(frame) & 0xFF == 0


def extract_data(frame: bytes) -> bytes | None:
    if not is_valid(frame):
        return None
    return frame[2:-1]


def main(argv: list[str]) -> int:
    if not argv:
        print("usage: frame_check.py <hex-frame> [hex-frame ...]", file=sys.stderr)
        return 2
    rc = 0
    for token in argv:
        try:
            frame = bytes.fromhex(token.replace(" ", ""))
        except ValueError:
            print(f"INVALID_HEX {token}")
            rc = 1
            continue
        ok = is_valid(frame)
        data_repr = repr(extract_data(frame)) if ok else "None"
        print(f"{token} -> {'OK' if ok else 'BAD'} data={data_repr}")
        if not ok:
            rc = 1
    return rc


if __name__ == "__main__":
    raise SystemExit(main(sys.argv[1:]))
