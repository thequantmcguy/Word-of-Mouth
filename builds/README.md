# Builds

Drop **one** of these into the matching server. Minecraft **26.3**. Vanilla clients do not need anything.

| File | Goes in | Needs |
| --- | --- | --- |
| `word-of-mouth-*-fabric.jar` | Fabric `mods/` | [Fabric Loader](https://fabricmc.net/use/server/) + [Fabric API](https://modrinth.com/mod/fabric-api) |
| `word-of-mouth-*-quilt.jar` | Quilt `mods/` | [Quilt Loader](https://quiltmc.org/en/install/) + [Fabric API](https://modrinth.com/mod/fabric-api) (Quilted Fabric API is not ported past 26.1) |
| `word-of-mouth-*-neoforge.jar` | NeoForge `mods/` | 26.3 jar not shipped (26.3.0.1-beta userdev fails). `*-neoforge-1.0.0.jar` is 26.2 only |
| `word-of-mouth-*-paper.jar` | Paper `plugins/` | [Paper](https://papermc.io/downloads) 26.3 |

Do not install more than one of these on the same server.

Rebuild with `./gradlew build` — jars land here automatically.
