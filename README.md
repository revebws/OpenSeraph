# Seraph (Forge 1.8.9)

> **Support:** need help? Join our [Discord](https://discord.gg/Y9StNaabKh).

> **Credits:** Seraph was created by the original Seraph team. Join their [Discord](https://discord.gg/YuUzx2SP2C).

Gradle project rebuilt from `seraph.jar` (version 0.80.0).
The code is Java decompiled from obfuscated Kotlin: these are not the original sources.

## Building

You need JDK 21 (for Gradle) and JDK 8 (to compile the mod).

    ./gradlew build

On Windows, use `gradlew.bat build`.

The mod is `build/libs/seraph-0.80.0.jar`. Copy it to `mods` (Forge 1.8.9, 11.15.1.2318).
The `-dev.jar` file is not meant to be played with. `seraph.jar` is not needed to build.

## Where to find things (`src/main/java/si/seraph/mod`)

| Folder | Contents |
| --- | --- |
| `SeraphInitializer`, `Seraph` | startup and global state |
| `forge`, `asm` | coremod and changes to Minecraft |
| `command` | `/seraph ...` commands |
| `overlay` | player overlay, per game mode |
| `config`, `ui` | configuration and settings screen (Ultralight) |
| `plugin` | JavaScript plugins (API described in `src/main/resources/si/seraph/mod/plugin.d.ts`) |
| `api`, `network` | Seraph servers, Hypixel, websocket |
| `feature`, `util` | other features and helpers |

The original names were lost. The current ones were chosen by reading the code:
if one is misleading, please fix it.
Be careful when renaming:

- `SeraphLoadingPlugin` and `SeraphClassTransformer`: their names are written in the manifest or in strings;
- the `onXxx` methods of the `asm/*Transformer` classes: the patched bytecode calls them by name;
- the methods described in `plugin.d.ts`: JavaScript plugins call them by name.

## Contributing

1. Open the folder in IntelliJ IDEA (Gradle project, JDK 21 for Gradle).
2. Make your change, then run `./gradlew build`.
3. Test the jar in Minecraft 1.8.9 before opening a pull request.

There are no automated tests: say what you checked in game.

## Good to know

- The `*.seraph.si` servers are down: sign-in, tags, blacklist and websocket do not work.
  To use another server, set the `seraph.api.url` property.
- Crash reports used to go to the previous authors. They are disabled unless you set
  `-Dseraph.sentry.dsn=<your DSN>`.
- `libs/ultralight-bindings-1.0.0.jar` comes from the original jar (no equivalent public release was found).

## License

[MIT](LICENSE). Published with the permission of the original authors.
The license does not cover third-party components, such as `libs/ultralight-bindings-1.0.0.jar`,
which keep their own terms.
