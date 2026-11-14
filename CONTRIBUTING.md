# Contributing to Ranked NH

Report bugs and suggest changes through [GitHub issues](https://github.com/ImBenHayward/ranked-nh/issues). Include the steps to reproduce a problem and any visible error. Do not include access keys, game-login files or unredacted logs.

## Building from source

Use Java 11 or newer. From the repository root, run:

```sh
./gradlew test jar
```

The tests cover queue actions during polling, region selection across refreshes, loadout comparison, report handling and rank assets. They use local fixtures and do not require an NH access key or a live game account.

## Running a development client

```sh
./gradlew run
```

For a Jagex account, follow [RuneLite's development-login instructions](https://github.com/runelite/runelite/wiki/Using-Jagex-Accounts). Normal Plugin Hub installation does not need this development login setup.

## Review and licensing

Plugin Hub uses its standard build for this repository. [Review notes](REVIEW.md) describe the network calls, game interfaces and bundled animations. Read [the data policy](PRIVACY.md) before changing observation or reporting behaviour.

The entire repository, including the rank artwork and original reveal audio, uses the [BSD 2-Clause licence](LICENSE). Keep the [asset notices](ASSET-LICENSE.md) and third-party attribution with their resources.
