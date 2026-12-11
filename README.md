# Hubble

![License](https://img.shields.io/badge/license-MPL--2.0-blue)
![Kotlin](https://img.shields.io/badge/Kotlin-2.2.21-blue?logo=kotlin)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.12.0-4285F4)

## About

Unofficial read-only GitHub client for Android and desktop.

## Dependencies

- JDK 21
- Android SDK with platform 37
- Gradle, via the included wrapper
- [primer-compose](https://github.com/AnmiTaliDev/primer-compose), as a git submodule

## Build

Set `ANDROID_HOME`, then:

```
git submodule update --init
./gradlew :app:run
./gradlew :androidApp:assembleDebug
```

## Sign in

Hubble uses the OAuth device flow.

1. Create an OAuth app at https://github.com/settings/developers and enable Device Flow.
2. Put its client ID into `GITHUB_CLIENT_ID` in `app/src/commonMain/kotlin/dev/anmitali/hubble/github/GitHubConfig.kt`.

The app requests the `read:user` and `repo` scopes. The `repo` scope is needed to list private repositories and also grants write access.

The token is stored in `~/.config/hubble/token` on desktop and in private app preferences on Android.

## Trademarks

Hubble is not affiliated with, endorsed by, or supported by GitHub, Inc. "GitHub" and "Primer" are trademarks of GitHub, Inc., used here only to describe compatibility.

## Documentation

See [CONTRIBUTING.md](CONTRIBUTING.md) for contribution guidelines.

## License

MPL-2.0. See [LICENSE](LICENSE).
