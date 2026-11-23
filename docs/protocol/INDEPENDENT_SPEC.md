# Independent SDL specification — evidence register

This document records only facts with an identified independent source.
It deliberately does **not** reproduce upstream `main.py`, `sim.py`, or
`SdlProtocol.kt`. Items without independent evidence are marked `UNKNOWN`.

## Status

The public candidate currently implements only the transport/frame primitives that
are supported by the evidence below. Full parameter decoding and DTC diagnostics are
`UNKNOWN` for independent implementation purposes and are **not implemented** here.

## Evidence register

| # | Fact | Source (independent evidence) | Can be implemented now? |
|---|---|---|---|
| 1 | The vehicle bus is Suzuki SDL (Serial Data Line). | Owner-provided fact in the project brief; owner's local notes `README-ГДЕ-ЧТО.txt`. | Yes, as a named transport family. |
| 2 | Connection is through an FTDI USB-UART adapter. | Owner's local setup notes and Android USB device filter in the original app (own UI integration). | Yes, at integration level. |
| 3 | Line speed is 7812 baud, 8N1. | Owner-provided fact; repeated in owner's local notes. | Yes. |
| 4 | A frame has four logical parts: header, length, data, checksum. | Owner-provided fact in the project brief. | Yes. |
| 5 | Checksum is `(-sum(frame_bytes)) & 0xFF`, i.e. the sum of all frame bytes modulo 256 is zero. | Owner-provided fact; independently verified against the example byte sequences in the owner's local test notes (`10 03 ed`, `13 06 04 05 08 d6`). | Yes. |
| 6 | There are separate polling groups for live parameters and DTC. | Owner-provided fact in the project brief. | Partially: group separation can be represented; contents are `UNKNOWN`. |
| 7 | Historical protocol research started on G13BB with ECU 33920-65GP. | Owner's upstream attribution notes and original scan documentation states this; owner confirmed in brief. | Yes, as historical metadata only. |
| 8 | Current Android fuel profile is G16B. | Owner-provided fact; current screenshot of the app settings/labels. | Yes, as a profile label. |
| 9 | G16B injectors ~202 cm³/min, deadtime ~0.8 ms, batch injection ×4, voltage correction. | Owner-provided fact in brief and owner's local notes. | Formula implementation is `UNKNOWN` until independently validated; constants may be stored as metadata. |
| 10 | `CAL = 1.0`; untuned accuracy ~10–15%. | Owner-provided fact and owner's local notes. | Yes, as metadata/warning. |
| 11 | Reference ranges: idle 750–850 rpm, coolant 85–100 °C, injection 2–3.5 ms, MAP 25–35 kPa, voltage 13.7–14.4 V, ignition advance 8–16°. | Owner's manual/fixkick notes (`README-ГДЕ-ЧТО.txt`) and app screenshots. | Yes, as advisory thresholds only. |
| 12 | Exact OBD address-to-parameter map used by the old app. | `UNKNOWN` for independent use: the only available map came from upstream-derived source and upstream-generated CSV headers. | **No** — do not implement. |
| 13 | Exact per-address decoding formulas. | `UNKNOWN` for independent use: derived from upstream investigation, not independently re-derived here. | **No** — do not implement. |
| 14 | DTC byte semantics and fault-code table. | `UNKNOWN`. | **No** — do not implement. |
| 15 | Binary captures of raw AUTEL exchange or independently captured bus traces. | No such raw binary capture was found in the working tree. Only upstream-produced CSV logs exist, and their columns depend on upstream decoding. | **No** — do not use as independent evidence. |

## What may be implemented independently now

1. Baud-rate constant and FTDI transport configuration.
2. Frame assembly and checksum generation/validation from facts 4–5.
3. Length validation and incomplete-frame rejection.
4. Representation of a live-polling group and a DTC group as opaque address lists,
   without assigning parameter meanings to addresses.
5. Storage of G16B constants and advisory ranges as metadata.

## What remains blocked

- Parameter decoding requires independently established address semantics.
- Fuel calculation from live ECU data requires independently verified raw-to-physical
  conversions, not only injector constants.
- DTC reporting requires an independent DTC code table.
- Recovering these from upstream files, or translating them into another language,
  would not be a clean-room implementation.

## Required next evidence

To implement diagnostics independently, obtain at least one of:

1. raw binary logs captured with an independent passive tool,
2. a documented measurement procedure linking addresses to observed physical values,
3. a authoritative protocol document that can be cited and redistributed,
4. written permission from the upstream author to use the existing mapping.
