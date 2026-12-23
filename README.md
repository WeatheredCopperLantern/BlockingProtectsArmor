# Blocking Protects Armor

A Hytale server plugin that stops worn armor from losing durability when a hit is **blocked**.

In vanilla Hytale, every hit that causes durability loss wears down a random piece of the target's
armor, even when the hit was blocked with a shield or weapon. This plugin makes blocked hits leave
armor durability untouched. Unblocked hits wear down armor as usual.

## How it works

- When a hit is blocked, vanilla Hytale marks it as blocked. Blocking also drains stamina, which
  already checks this mark; the armor durability system does not.
- On startup, the plugin replaces the vanilla armor durability system with a subclass of it. The
  subclass skips hits marked as blocked and hands every other hit to the vanilla code.
- Because the vanilla code still does the work, everything else stays vanilla: which entities are
  affected, which damage causes cause durability loss, how the armor piece is picked, and what
  happens when a piece breaks.
- A hit only counts as blocked if vanilla says so. That means the held item has damage modifiers
  for that kind of damage, or, for directional blocking, the attacker is within the guard's angle.
  Hits from behind still wear down armor.
- When the plugin shuts down, the vanilla system is restored.

There is no configuration.

## Installation

1. Download the plugin JAR or build it yourself (see below).
2. Put it in your server's `mods` folder.
3. Start the server.

Supported server versions: `>=0.8.3 <0.9.0`.

## Building

Requires Java 25. The Gradle wrapper is included.

```bash
# Set up the local Hytale development environment (first time only)
./gradlew setupHytaleDev

# Build the plugin JAR
./gradlew build

# Run a local development server with the plugin loaded
./gradlew runServer
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

This project uses AzureDoom's [Hytale Gradle Plugin](https://github.com/AzureDoom/Hytale-Gradle-Plugin).
`manifest.json` is generated from the values in `gradle.properties`.

## License

MIT. See [LICENSE](LICENSE).
