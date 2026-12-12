# DispenserDrop

A Fabric mod for **Minecraft Java 26.3**.

## What it does

- A lever between two dispensers can still power both dispensers normally.
- Rig Mode only changes the dispenser on the **left side of the lever's facing direction**.
- With Rig Mode ON, inventory slots **7, 8 and 9** are each given five times the selection weight of slots 1–6.
- The right-hand dispenser keeps vanilla random slot selection.
- With Rig Mode OFF, both dispensers use vanilla random slot selection.

The preferred inventory slots are:

| Slot | Item |
|---:|---|
| 1 | Dirt |
| 2 | Iron Block |
| 3 | Gold Block |
| 4 | Diamond Block |
| 5 | Gilded Blackstone |
| 6 | Ancient Debris |
| 7 | Netherite Ingot |
| 8 | Mace |
| 9 | Trident |

The mod weights the **slot numbers**, not the item IDs. Put the listed items in those slots to get the intended result.

## Commands

- `/dispenserdrop rig` — toggle Rig Mode ON/OFF.
- `/dispenserdrop status` — show the current Rig Mode state.

Rig Mode is a server-side toggle and resets to OFF when the world/server restarts.

## Build

Requirements:
- JDK 25
- Gradle 9.6 or newer

Run:

```sh
gradle build
```

The built mod jar will be in `build/libs/`.

## Install

1. Install Fabric Loader for Minecraft 26.3.
2. Install the matching Fabric API for Minecraft 26.3.
3. Put the DispenserDrop jar into your `mods` folder.
4. Start a singleplayer world.
5. Put two dispensers on opposite sides of a lever.
6. Make sure the lever's facing direction points toward the side you want to use as the reference for left/right.
7. Run `/dispenserdrop rig` to enable Rig Mode.

## Important testing note

This is the first implementation. The lever orientation and weighted selection should be tested in a 26.3 world before relying on it in a multiplayer setup. In multiplayer, the mod must be installed on the server for server-side dispenser selection to change.
