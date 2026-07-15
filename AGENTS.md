# AGENTS.md

## Cursor Cloud specific instructions

### What this repository is

This repo is **not a conventional buildable application**. It is the **decompiled
output of an Android APK** (jadx-style Java reconstruction) for the
**Kleinanzeigen** app (`com.ebay.kleinanzeigen`, versionName `2026.20.1`).

- `sources/` — ~22k decompiled `.java` files (app code under `ebk/…` and
  `com/ebay/kleinanzeigen/…`, plus many bundled third-party SDK packages, some
  heavily obfuscated: `atd`, single-letter classes, etc.).
- `resources/` — the unpacked APK resources: `AndroidManifest.xml`, `res/`,
  `assets/`, `META-INF/`, `.properties`/`.proto` files, `firebase/`, `google/`.

There is **no build system** (no Gradle/Maven), **no package manager / lockfile**,
**no dev server**, and **no binary artifacts** (no `.apk`/`.dex`/`.jar`). Git
history is a single "Initial commit". The primary developer activity here is
**static analysis** of the decompiled code and resources.

### Consequences (important gotchas)

- **You cannot rebuild this into a runnable APK.** jadx-decompiled Java is lossy
  and non-compilable (obfuscated names, missing symbols, decompiler artifacts).
  Do **not** attempt `javac` over `sources/` — it will not compile. `apktool`
  round-tripping is also not possible because there is no APK/smali here, only
  decompiled Java + extracted resources.
- **There is no service to run and no ports.** All backends the app talks to are
  hosted production services (Kleinanzeigen API, Firebase, Google Play Services,
  Adyen, Algolia, etc.) reachable only over HTTPS with real credentials. They are
  not runnable/mockable from this repo.
- **No lint config and no automated tests** exist in the repo.

### How to navigate / analyze

- Use `Grep`/`rg` and `Read` to search the decompiled sources. App-specific code
  lives under `sources/ebk/` and `sources/com/ebay/kleinanzeigen/`.
- Inspect app metadata in `resources/AndroidManifest.xml` (package, version,
  permissions, activities/services/providers; launcher is
  `ebk.ui.splash.SplashActivity`).
- Config/assets: `resources/assets/`, `resources/firebase/`, `resources/google/`.

### The one buildable/runnable artifact: Protocol Buffers

`resources/*.proto` are real, clean `proto3` schemas (Firebase FireLog client
analytics + Cloud Messaging events). They are the only thing you can actually
build and run against. Toolchain: `protoc` + Python `protobuf` runtime (installed
by the update script).

- Build (compile schemas): note `messaging_event_extension.proto` imports
  `messaging_event.proto`, so pass `-I resources`:
  `protoc -I resources --python_out=<out_dir> resources/client_analytics.proto resources/messaging_event.proto resources/messaging_event_extension.proto`
- The generated `*_pb2.py` files can then be imported to construct / serialize /
  parse messages. Generate into a scratch dir (e.g. `/tmp`); do not commit
  generated code into the repo.

### Tooling available

JDK 21, Python 3.12, and Node 22 are preinstalled on the base image. The update
script additionally installs `protobuf-compiler` (`protoc`) and the Python
`protobuf` runtime for the proto workflow above.
