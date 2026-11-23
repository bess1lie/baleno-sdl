# Architecture — public independent candidate

This candidate is intentionally smaller than the original internal project. It keeps
only components whose provenance is clear.

```mermaid
flowchart LR
    OWNER[Owner-provided protocol facts] --> SPEC[INDEPENDENT_SPEC.md]
    SPEC --> CORE[SdlFrameCodec: framing + checksum]
    SPEC --> CHECK[frame_check.py CLI]
    CORE --> KTESTS[Kotlin/JUnit tests]
    CHECK --> PTESTS[Python/unittest tests]
    UI[Original Android UI and screenshots] --> README[Project showcase]
    CORE --> README
    CHECK --> README
```

## What is implemented

| Component | Status | Evidence |
|---|---|---|
| Frame assembly/validation (Kotlin) | Implemented | INDEPENDENT_SPEC facts 4–5 |
| Frame assembly/validation (Python) | Implemented | INDEPENDENT_SPEC facts 4–5 |
| FTDI transport | Not implemented in this candidate; only documented | fact 2–3 |
| Parameter decoding | Not implemented | UNKNOWN facts 12–13 |
| DTC diagnostics | Not implemented | UNKNOWN fact 14 |
| Fuel profile constants G16B | Documented only | facts 9–11 |
| Android UI screenshots | Preserved from the owner's working build | real device captures |

See `docs/protocol/INDEPENDENT_SPEC.md` for the evidence register.
