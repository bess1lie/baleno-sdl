# Third-party notices — Baleno SDL public candidate

## Upstream Suzuki SDL (excluded)

`thatdevsherry/suzuki_sdl` — https://codeberg.org/thatdevsherry/suzuki_sdl
(mirror: https://github.com/thatdevsherry/suzuki_sdl) — has no detected license.
No upstream source files are included in this candidate.

The following were deliberately excluded: `unzipped/suzuki_sdl/main.py`, `sim.py`,
all Python scripts importing them, the upstream-derived `SdlProtocol.kt`, the old
`test_sdl.py`, generated logs, and old APKs.

## Included own components

- Independent `SdlFrameCodec.kt` and tests — based only on the owner-provided facts in
  `docs/protocol/INDEPENDENT_SPEC.md`.
- Independent `tools/frame_check.py` and tests — same evidence base.
- Markdown documentation and technical diagrams authored for this candidate.
- Wordmark SVG authored for the Baleno SDL project.
- Real device screenshots from the owner's working prototype; demo frames explicitly labelled.

## Build dependencies

Kotlin/JUnit and Gradle are development/build dependencies only and are not vendored.
No SDK/JDK/Gradle binaries are part of this repository.
