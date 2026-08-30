# Word of Mouth

Inspired by [Share the Spare](https://modrinth.com/mod/share-the-spare-by-jlscsr) by **[jlscsr](https://modrinth.com/user/jlscsr)**. That mod is the original idea this project follows.

Tired of being the only one who did the zombie villager arc while your teammates get full price trades? Yeah. This fixes that.

When someone cures a zombie villager, everyone on the server gets the discount — not just the hero who wasted 8 minutes babysitting a shaking villager.

## How does it actually work?

Minecraft already has a system called gossip — villagers internally remember who cured them and reward that player with discounts. Normally this only applies to the curer.

This mod simply tells the villager that everyone cured it. That's it. No fake data, no hacks — it uses the exact same gossip system Minecraft already uses, just for all players instead of one.

## What it does

- Someone cures a villager → whole server benefits, no questions asked
- Join late? You're synced automatically. We don't leave people behind
- Already cured villagers before you installed this? They get shared too, the next time they're loaded
- Server restart? Still works. Discounts live in the world save, not in RAM and prayers
- Already got the discount? It skips you. It's not stupid
- No commands. No config. Just install and forget it exists.

## Install

**Minecraft 26.2 + Fabric.** Server-side only.

1. Install [Fabric Loader](https://fabricmc.net/use/server/) and [Fabric API](https://modrinth.com/mod/fabric-api) for 26.2
2. Drop `word-of-mouth-1.0.0.jar` into the server `mods` folder
3. Restart the server

Players do not need the mod. Vanilla clients work.

## Credits

**[Share the Spare](https://modrinth.com/mod/share-the-spare-by-jlscsr)** by **[jlscsr](https://modrinth.com/user/jlscsr)** is the inspiration for Word of Mouth. jlscsr built the original Fabric mod that shares cured-villager discounts through vanilla gossip, and wrote the description this project is based on.

If you play 1.21.x or 26.1.x, use [Share the Spare](https://modrinth.com/mod/share-the-spare-by-jlscsr). Word of Mouth is the 26.2 port of that idea.
