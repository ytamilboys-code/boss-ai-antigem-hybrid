# Building BOSS AI

Run these commands from the repository root on a build host with JDK 21, Go as specified in [agy_ide_bridge/go.mod](../agy_ide_bridge/go.mod), and Android SDK command-line tools. Configure the SDK through `ANDROID_HOME` or `sdk.dir` in `local.properties`. The [build workflow](../.github/workflows/boss-ai-build.yml) installs SDK platforms `android-37.1` and `android-36` and build tools `36.0.0`. Install `xz` for bridge packaging.

## APKs and app bundle

```sh
# ARM64 debug APK (Gradle's debug signing)
./gradlew :app:assembleDebug -Pabi=arm64

# ARM64 release APK and Android App Bundle (configure signing first)
./gradlew :app:assembleRelease :app:bundleRelease -Pabi=arm64
```

Gradle writes APKs under `app/build/outputs/apk/` and the release AAB under `app/build/outputs/bundle/release/`. Add `-Pnetcap=bundle` to match the CI release's bundled Network Interceptor configuration. For a Play submission, complete the [Play Store checklist](PLAY_STORE_CHECKLIST.md) first.

## Release signing

Set these environment variables in a local shell or inject them through the CI secret store.

| Variable | Value |
| --- | --- |
| `BOSS_AI_KEYSTORE_PATH` | Absolute path to the keystore. Gradle also accepts `RELEASE_STORE_FILE`. |
| `BOSS_AI_STORE_PASSWORD` | Keystore password. |
| `BOSS_AI_KEY_ALIAS` | Key alias. Defaults to `bossai`. |
| `BOSS_AI_KEY_PASSWORD` | Private-key password. |

Keep the keystore and passwords outside Git. CI can reconstruct a stable keystore from `RELEASE_KEYSTORE_BASE64`. Its generated fallback key is ephemeral and suitable for CI artifacts only. Verify an APK with `apksigner verify --print-certs <apk>` and a signed bundle with `jarsigner -verify <aab>`. Check the certificate against the intended signing or upload key.

## Go bridge

The Android build compiles and packages the Go bridge automatically. To compile the standalone Android binary or the static Linux binary for the chroot separately, run the corresponding Gradle task.

```sh
./gradlew :app:buildAgyIdeBridge -Pabi=arm64
./gradlew :app:buildAgyIdeBridgeLinux -Pabi=arm64
```

The binaries are written under `app/build/intermediates/agyIdeBridge/`. The Android build uses `GOOS=android`, `GOARCH=arm64`, and disables cgo for ARM64. The `-Pabi=x86_64` build uses `GOARCH=amd64` and requires the Android NDK's API 24 clang for cgo. See [app/build.gradle.kts](../app/build.gradle.kts) for the NDK lookup and packaging steps.

## Package IDs and the 10-byte Termux rule

Release uses `ai.bossai1`, ARM64 debug uses `ai.bossdev`, and x86_64 debug uses `ai.antigem`. Each is ten ASCII bytes, the same width as `com.termux`. The embedded Termux environment replaces compiled-in prefixes with an equal-width package path. A different byte count requires rebuilding the bootstrap and affected packages or redesigning relocation. Treat any application ID change as an Android app identity change, including its private data and signing/update path. See [TermuxRelocation.kt](../app/src/main/java/ai/antigem/data/local/TermuxRelocation.kt).
