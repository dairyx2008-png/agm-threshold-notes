# agm-threshold-notes

_Working notes for a small project. Usable as a starting point; not hardened for production._

## Where it is at

Helps you pick a match threshold for the members from your own photos instead of guessing. The use case I had in mind: checks that a member voting in person at a meeting is on the roll, once.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## What I learned

- It is only as good as your sample. Fifty faces from one office will not predict a public gate.
- The sweep maths is plain Kotlin with unit tests in `app/src/test`, so you can trust or change it without a phone.
- Keep the test photos off the repo. `.gitignore` already skips common image extensions.
- Rolls change between meetings. Rebuild the gallery from the current roll each time instead of carrying the old one.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.82 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] Pairwise comparison across a batch
- [ ] CSV export of the sweep
- [ ] Plot FAR/FRR curves
- [ ] Separate runs per lighting condition
- [ ] Pick the threshold for a target FAR automatically

## Running it

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Use a physical device; liveness needs a real camera.
- [ ] Select a folder's worth of photos named `person_1.jpg`, `person_2.jpg`... and read the table.

## See also

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
