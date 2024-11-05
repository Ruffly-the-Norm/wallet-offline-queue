# Wallet login: offline queue and sync

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![license](https://img.shields.io/badge/license-MIT-green)

## Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Policy reference](#policy-reference)
- [Build and run](#build-and-run)
- [See also](#see-also)

## Overview

Works with no signal at the login screen and syncs decision results to your server whenever a connection appears.

Each decision goes into a small SQLite outbox. A WorkManager `CoroutineWorker` posts pending rows to your endpoint when the network is available, backs off on failure, and deletes rows only after a 2xx. Only the result and ids are sent, never an image.

## Architecture

```
  identify --> Outbox (SQLite) --> SyncWorker (WorkManager) --> your endpoint
                                          |
                              retry with backoff, delete only after 2xx
```

Files:

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Outbox.kt`
- `Policy.kt`
- `SyncWorker.kt`
- `Ui.kt`

## Policy reference

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.85 | similarity needed to count as the same user |
| `Policy.LIVENESS` | 0.65 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 20 | seconds before the same user can trigger again |
| `Policy.MAX_FAILS` | 3 | failed tries before it hands over to a person |

## Build and run

`app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android. Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`). Sync Gradle in Android Studio (JDK 17). Deploy to a phone, not an emulator. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## See also

- The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.
- For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
