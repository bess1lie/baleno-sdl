# Baleno SDL

[Русский](README.md) · **English**

An experimental Suzuki SDL frame codec for studying the Baleno diagnostics protocol. The public repository documents the verified frame layout and relates it to independent checks.

**Status:** experimental frame-level prototype. No GitHub releases have been published.

## What you can study

- The [independent specification](docs/protocol/INDEPENDENT_SPEC.md) and the limits of the verified material.
- The Kotlin codec and Python frame checker. The public implementation builds and parses frames and checks length and checksum.
- The [architecture](docs/architecture/overview.md) and the Kotlin/JUnit and Python/unittest tests.

Use the frame checker offline with synthetic examples or local recordings with personal data removed. A valid length and checksum establish the frame format. Payload interpretation and compatibility with a specific ECU require separate validation.

## Original prototype demo

The screenshot shows the previous prototype in Demo Mode. The readings are illustrative and no ECU was connected when the screenshot was taken. See the [gallery](docs/screenshots/README.md) for more screens and notes.

![Cockpit of the original prototype in Demo Mode](docs/screenshots/cockpit-landscape-demo.png)

## Local checks

From the repository root, run the Python tests and check the two examples below. Both print `OK`. The first has an empty payload and the second displays three bytes.

```bash
python3 -m unittest discover -s tools/tests -v
python3 tools/frame_check.py 1003ed 1306040508d6
```

Kotlin tests require local JDK 17 and Gradle 8.7. The toolchain is not included.

## Implementation limits and rights

The public version covers the frame layer. Live ECU readings, DTC reading, fuel consumption estimates and support for additional ECUs remain outside its scope. The [specification](docs/protocol/INDEPENDENT_SPEC.md) documents where the earlier prototype's addresses and formulas came from.

Source access does not grant reuse rights. No open-source license has been granted. See [third-party notices](THIRD_PARTY_NOTICES.md) and the [roadmap](ROADMAP.md).
