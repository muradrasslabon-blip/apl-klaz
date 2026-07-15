# AGENTS.md

## Cursor Cloud specific instructions

### What this repository is

This repository is **not a buildable software project**. It is a **decompiled Android
APK** (JADX-style Java output) for the Kleinanzeigen app
(`com.ebay.kleinanzeigen`, `versionName 2026.20.1`, see
`resources/AndroidManifest.xml`). It contains only two top-level directories:

- `sources/` — ~21.9k decompiled `.java` files. Many packages are obfuscated
  (e.g. `HIeZrCKd/`, `j$/`, `tSRLqt/`) and sit alongside recognizable third-party
  SDKs (`androidx/`, `okhttp3/`, `retrofit2/`, `com/google/...`, etc.). App code
  lives mainly under `sources/ebk/` and `sources/com/ebay/`.
- `resources/` — extracted APK resources: `AndroidManifest.xml`, `res/`,
  `assets/`, `.proto` files, `.properties` version stamps, and Firebase/Google
  config.

### There is nothing to build, run, lint, or test

- **No build system / package manager**: there is no Gradle, `build.gradle`,
  `settings.gradle`, `gradlew`, `pom.xml`, `package.json`, `Makefile`,
  `Dockerfile`, or `docker-compose`. Do not look for a dev server, ports,
  databases, or services — there are none.
- **The code is not compilable**: it is decompiled + obfuscated output.
  Decompilation is partial (for example `ebk.ui.splash.SplashActivity` is
  referenced by the manifest but has no clean standalone `.java` file). Do not
  attempt to compile, `javac`, or re-assemble it.
- **The app cannot be run from this repo**: end-to-end execution would require
  the original (non-decompiled) project or a signed APK, an Android
  device/emulator with Google Play Services, and network access to the live
  Kleinanzeigen backend (`gateway.kleinanzeigen.de`), Auth0
  (`login.kleinanzeigen.de`), Firebase/GMS, and various third-party SDK
  endpoints (Adyen, Algolia, Braze, Adjust, etc.). None of that is in scope here.

### How to actually work in this repo

Treat it as a **read-only code-inspection / reverse-engineering artifact**:

- Search decompiled code with `rg` (ripgrep is preinstalled), e.g.
  `rg "class Foo" sources/`.
- Inspect app metadata, permissions, and entry points in
  `resources/AndroidManifest.xml` (launcher activity is
  `ebk.ui.splash.SplashActivity`).
- Inspect bundled assets/config under `resources/assets/` and `resources/res/`.

The VM has `java`/`javac` (OpenJDK 21), `node` (v22), and `python3` available,
but none are needed for the intended use (browsing/searching decompiled code).
