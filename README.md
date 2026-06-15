# Advanced Anvil

A technical optimization mod for NeoForge that overhauls the vanilla Minecraft Anvil mechanics, giving players complete control over enchanting, repairs, and experience costs without the arbitrary restrictions of the base game.

## Features

* **Flat Experience Cost:** Say goodbye to exponential level scaling. The anvil calculates costs based on flat experience points rather than entire levels. An enchantment that costs 10 XP points will consume exactly that, whether you are level 10 or level 1000.
* **Unlocked Enchantment Caps:** Allows enchantment merging and leveling all the way up to **Level 255**.
* **Bypass Restrictions:** Ignores vanilla enchantment conflicts and allows you to apply any enchantment to any item type.
* **Free Renaming:** Renaming items no longer penalizes your experience bar or inflates future repair costs.
* **Custom Name Remover:** Has it ever happened to you that you mistakenly renamed an item, and then you had to keep the name in cursive forever also if you give it the same name as the default? That's not an issue anymore since now if you set an empty name, or the default one for the selected language will reset it completely.
* **Custom Visuals & Data:** Features an updated Netherite-themed 3D model with emissive textures that emit a subtle light level of 3 in the dark.
* **Fully Configurable:** The maximum level of enchantments, the enchants conflicts and the item enchantability restrictions can be configured via the advancedanvil-server.toml file.

---

## Technical Specifications & Requirements

* **Target Platform:** Minecraft 1.21.1
* **Mod Loader:** NeoForge (Target Version: `21.1.233+`)
* **Java Version:** Java 21 (Toolchain configured via Foojay)
* **Mining Tier:** Requires a **Diamond Pickaxe** or better to be mined and dropped correctly.
* **Performance Optimized:** Implements custom voxel shape definitions and specific ambient occlusion overrides (`noOcclusion()`) to guarantee seamless rendering with zero server-side TPS or client-side FPS lag.

---

## Development & Compilation

The project utilizes automated Data Generation (Datagen) for blockstates, models, recipes, and loot tables.

### Setup and Building

1. Clone the repository:
   ```bash
   git clone [https://github.com/KISSENE3/AdvancedAnvil.git](https://github.com/KISSENE3/AdvancedAnvil.git)