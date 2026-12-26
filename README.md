<p align="center">
  <img src="https://i.imgur.com/JSVcldU.png" alt="RTP Banner" width="100%">
</p>

<h1 align="center">RTP — Random Teleport</h1>

<p align="center">
  <b>A powerful and configurable random teleportation plugin for Minecraft servers.</b><br>
  Control teleport destinations, world restrictions, cooldowns, and more.
</p>

<p align="center">
  <a href="https://itzbrezzx.github.io/RTP/"><img src="https://img.shields.io/badge/Wiki-Official%20Documentation-2F80ED?style=for-the-badge" alt="Official Wiki"></a>
  <a href="https://github.com/ItzBrezzX/RTP"><img src="https://img.shields.io/badge/Source-GitHub-181717?style=for-the-badge&logo=github" alt="GitHub"></a>
  <a href="https://discord.gg/sJntkJKm"><img src="https://img.shields.io/badge/Discord-Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Discord"></a>
  <a href="https://www.gnu.org/licenses/gpl-3.0"><img src="https://img.shields.io/badge/License-GPL--3.0-blue?style=for-the-badge" alt="GPL-3.0"></a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Version-1.0-informational?style=flat-square" alt="Version 1.0">
  <img src="https://img.shields.io/badge/API-1.13%2B-orange?style=flat-square" alt="API 1.13+">
  <img src="https://img.shields.io/badge/Folia-Supported-brightgreen?style=flat-square" alt="Folia supported">
  <img src="https://img.shields.io/badge/Java-Minecraft-yellow?style=flat-square&logo=java" alt="Java">
</p>

---

## Overview

**RTP** is a random teleportation plugin designed to give Minecraft server administrators greater control over player teleportation.

Configure world boundaries, custom teleportation ranges, biome restrictions, cooldowns, warmup delays, permission groups, and optional integrations with popular protection and economy plugins.

Whether you're running a survival server, SMP, or a multi-world network, RTP provides the configuration options needed to tailor random teleportation to your server.

## Features

| Feature | Description |
| --- | --- |
| Random Teleportation | Find suitable random destinations for players. |
| WorldBorder Support | Respect configured world boundaries. |
| Custom World Settings | Configure RTP individually for each world. |
| Biome Restrictions | Control which biomes can be selected. |
| Block Restrictions | Prevent teleportation onto blacklisted blocks. |
| Cooldowns | Set configurable teleportation cooldowns. |
| Warmup Delay | Add a delay before teleportation. |
| Teleport Queue | Pre-generate suitable teleport locations. |
| Permission Groups | Apply different RTP settings to different groups. |
| Economy Support | Configure teleportation costs through Vault. |
| Protection Compatibility | Configure supported claim and region integrations. |
| Folia Support | Folia support is declared in the plugin metadata. |

## Configuration

RTP provides extensive configuration options to customize how teleportation works.

- **World Settings** — Configure individual world centers, ranges, and height limits.
- **Custom Worlds** — Define separate teleportation settings for specific worlds.
- **World Overrides** — Redirect teleportation from one world to another.
- **Biome Settings** — Configure allowed biomes for random destinations.
- **Block Blacklists** — Prevent unwanted landing locations.
- **Cooldown Settings** — Customize cooldown duration and world-specific behavior.
- **Delay Settings** — Configure warmup time and movement cancellation.
- **Permission Groups** — Set different restrictions, prices, and cooldowns.
- **First Join** — Optionally teleport players when they first join.
- **Death Teleportation** — Configure RTP after death.
- **Debugger** — Enable diagnostic options for troubleshooting.

## Commands

| Command | Description |
| --- | --- |
| `/rtp` | Randomly teleport to a location. |
| `/brtp` | Alias for `/rtp`. |
| `/randomtp` | Alias for `/rtp`. |
| `/wild` | Alias for `/rtp`. |
| `/wildtp` | Alias for `/rtp`. |

## Permissions

| Permission | Description |
| --- | --- |
| `rtp.use` | Use the RTP command. |
| `rtp.version` | View plugin version information. |
| `rtp.world` | Use world-related RTP. |
| `rtp.world.*` | Use RTP in all enabled worlds. |
| `rtp.player` | Teleport another player. |
| `rtp.biome` | Teleport to a specific biome. |
| `rtp.location` | Use a specific RTP location. |
| `rtp.sign` | Create RTP signs. |
| `rtp.group.*` | Access permission-based RTP groups. |
| `rtp.bypass.cooldown` | Bypass cooldown restrictions. |
| `rtp.bypass.delay` | Bypass teleportation delay. |
| `rtp.bypass.economy` | Bypass teleportation costs. |
| `rtp.bypass.hunger` | Bypass hunger restrictions. |
| `rtp.reload` | Reload plugin configuration. |
| `rtp.updater` | Receive update notifications. |
| `rtp.info` | View RTP world information. |
| `rtp.test` | Access debugger tests. |
| `rtp.edit` | Edit RTP world settings. |
| `rtp.*` | Access all RTP permissions. |

## Supported Platforms

RTP declares compatibility with the following server platforms:

<p align="center">
  <img src="https://cdn.jsdelivr.net/gh/xena-studios/brand@1/badges/plugins/xplots/compact/folia.svg" height="32">
  <img src="https://cdn.jsdelivr.net/gh/xena-studios/brand@1/badges/plugins/xplots/compact/paper.svg" height="32">
  <img src="https://cdn.jsdelivr.net/gh/xena-studios/brand@1/badges/plugins/xplots/compact/purpur.svg" height="32">
  <img src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/spigot_vector.svg" height="32">
</p>

## Optional Integrations

RTP declares optional compatibility dependencies for several popular Minecraft plugins.

**Economy**

- [Vault](https://github.com/MilkBowl/Vault)

**Protection & Claims**

- WorldGuard
- GriefPrevention
- Towny
- RedProtect
- Factions
- Lands
- Residence
- Kingdoms
- hClaims
- GriefDefender
- UltimateClaims
- Pueblos

**Other Dependencies**

- ProtocolLib
- Multiverse-Core
- Essentials
- PlaceholderAPI

The availability and behavior of individual integrations depend on the installed plugin and its supported features.

## Installation

1. Download the RTP JAR from the [GitHub Releases](https://github.com/ItzBrezzX/RTP/releases) page.
2. Place the JAR inside your server's `plugins` directory.
3. Restart your Minecraft server.
4. Open the generated RTP configuration files.
5. Customize the settings according to your server.
6. Run `/rtp` in-game to test the plugin.

## Documentation

Find installation instructions, configuration details, commands, permissions, and integration information in the official documentation.

<p align="center">
  <a href="https://itzbrezzx.github.io/RTP/"><img src="https://img.shields.io/badge/READ%20THE%20DOCS-Official%20RTP%20Wiki-2F80ED?style=for-the-badge" alt="Read the official RTP Wiki"></a>
</p>

**Wiki:** https://itzbrezzx.github.io/RTP/

## Support & Community

Need help, found a bug, or have an idea for a new feature?

- **Discord:** [Join the community](https://discord.gg/sJntkJKm)
- **Bug Reports:** [Open an Issue](https://github.com/ItzBrezzX/RTP/issues)
- **Feature Requests:** [Submit a Suggestion](https://github.com/ItzBrezzX/RTP/issues)
- **Source Code:** [GitHub Repository](https://github.com/ItzBrezzX/RTP)

## Contributing

Contributions, suggestions, and bug reports are welcome.

If you want to improve RTP, fork the repository, make your changes, and submit a pull request. Please include a clear explanation of your changes and relevant information when reporting issues.

## License

RTP is distributed under the **GNU General Public License v3.0**.

See the [LICENSE](LICENSE) file for the full license text.

---

<p align="center">
  <b>RTP — Random Teleport</b><br>
  Developed by <b>KingBrezz</b><br><br>
  <a href="https://itzbrezzx.github.io/RTP/">Official Wiki</a> ·
  <a href="https://github.com/ItzBrezzX/RTP">GitHub</a> ·
  <a href="https://discord.gg/sJntkJKm">Discord</a>
</p>
