# PopulationDensity Documentation

PopulationDensity divides a world into regions and sends new players to one that still has space, resources and active neighbors. When that region fills up, the plugin opens the next one.

**On this page**

- [Getting started](#getting-started): installation and the settings to check first
- [How it works](#how-it-works): regions, spawning, teleportation and resource scans
- [Configuration](#configuration): every setting in `config.yml`, with defaults
- [FAQ](#faq): design decisions and common questions

**Other pages**

- [Commands and permissions](commands/README.md)
- [Developer API](api.md)

## Getting started

Read this section before you let players in.

### Requirements

- A Spigot or Paper server, version 26.3 or newer.
- No database and no other plugins are needed.

The plugin works best on a new server, but it also supports existing worlds with active players. If you have one, **read [Using an existing world](#using-an-existing-world) before you install it**.

### Installation

1. Start your server and explore the area around X 200, Z 200. This generates the chunks for the first region post.
2. Copy `PopulationDensity.jar` into your `plugins` folder.
3. Restart the server. The plugin creates `plugins/PopulationDensityData/config.yml`.
4. Edit the settings, then restart the server again to apply them.

### Settings to check first

| Setting | When to change it |
|---|---|
| [`ManagedWorldName`](#managedworldname) | **Required** if you have more than one normal (overworld) world. With only one, it's filled in for you. |
| [`CityWorldName`](#cityworldname) | You have a city or spawn world that players should be able to teleport to. |
| [`NewPlayersSpawnInHomeRegion`](#newplayersspawninhomeregion) | You want new players to start at your own spawn instead. |
| [`AutomaticallyScanRegions`](#automaticallyscanregions) | Your server has limited hardware. |

See [Configuration](#configuration) for everything else.

### Using an existing world

The plugin builds a post at the center of every region, which means one every 400 blocks. Each post replaces a 5 x 5 area of ground and clears the blocks above it. **If the server has only one normal world, this starts on the first launch, before you can edit the settings.**

Before you install the plugin:

1. Back up your world.
2. Create `plugins/PopulationDensityData/config.yml` with this content:

   ```yaml
   PopulationDensity:
     BuildRegionPosts: false
   ```

3. Install the plugin and check the region centers: X 200, Z 200, and every 400 blocks from there in each direction.
4. Move any builds that are in the way, for example with WorldEdit. Then set `BuildRegionPosts` to `true`, or leave it off.

Posts can't be moved sideways. To move one up, build a single-block stone platform above it and run `/addregionpost`. You can then remove the old post.

## How it works

### Regions

PopulationDensity invisibly divides the managed world into regions of 400 x 400 blocks. One region is **open** at a time. New players are sent there because it has space to build and easily accessible wood and ore.

The open region closes when its accessible resources run low or it gets crowded with builds. The next region then opens. Players who live in a closed region keep their homes and can stay as long as they like.

#### Region posts

Each region has a post at its center, where players arrive and teleport from. The blocks around it are protected. You can turn posts off with `BuildRegionPosts`.

#### Region order

Regions open in a tight spiral around X 0, Z 0, which keeps them close together. On a mature server, new players find older builds on some sides and wilderness on the others.

Regions without enough resources, usually oceans, deserts or treeless plains, are skipped. No new players are assigned to them, but anyone can still move in with `/movein`.

#### Region names

Names come from the `Region Name List` setting. When the list runs out, it starts again with numbers: `redstone`, `redstone1`, `redstone2`.

Regions the plugin hasn't opened yet have no name and count as **wilderness**. Admins can name them with `/nameregion`.

### Spawning and respawning

- **New players** start in the open region, which becomes their **home region**.
- **Players who die** without a bed or respawn anchor return to their home region, close to where they live.
- **Moving home:** players can use `/sethomeregion` (or `/movein`) in any region, as often as they like.

Both spawn behaviors can be turned off in the [configuration](#spawn-settings). If new players start at your own spawn, put up a sign that tells them about `/homeregion`.

### Teleportation

Players can teleport between regions, but only while standing next to a region post. They can trade and visit builds without using teleportation to escape fights or get out of a mine.

| Destination | Who can go there |
|---|---|
| A named region | Everyone, with `/visit <region name>` |
| A wilderness region | Players who live there, and players they `/invite` |

You can loosen or restrict this:

| Goal | Setting |
|---|---|
| Teleport from anywhere | `TeleportFromAnywhere: true` |
| Only between home region and city | `AllowTeleportation: false` |

See the [teleportation commands](commands/teleportation.md) for details.

### Resource scans

The plugin scans the open region at startup and then every six hours by default. If the region no longer qualifies, it opens the next one and scans that too, until it finds a suitable region.

| The scan checks | A region qualifies with |
|---|---|
| **Wood:** logs on the surface | At least 200 logs |
| **Ore:** ore exposed to air, on or near the surface | A resource score of at least 200 |
| **Space:** exposed blocks that don't occur naturally | At most 40,000 player blocks |

Ore that is fully enclosed in other blocks doesn't count. The default scan does count ore in sealed caves near the surface. The [advanced scan](#advancedscanstrategy) leaves those out.

All of these limits are [configurable](#scan-settings). To force a new region open, use `/addregion`. You should rarely need it.

## Configuration

Settings are in `plugins/PopulationDensityData/config.yml`, under `PopulationDensity`. Restart the server after changing them.

Some setting names contain spaces. Write them exactly as shown.

### World settings

| Setting | Default | Description |
|---|---|---|
| `ManagedWorldName` | Your only normal world, otherwise empty | World that is divided into regions |
| `CityWorldName` | Empty | World that `/cityregion` teleports to |
| `MaxDistanceFromSpawnToUseHomeRegion` | `25` | How close to the city spawn players must be to teleport out |

#### `ManagedWorldName`

The world where the plugin creates regions and posts. The plugin does nothing until this is set to an existing world. For worlds with existing builds, see [Using an existing world](#using-an-existing-world).

#### `CityWorldName`

The world with your city, shops or other shared builds. Players arrive at its spawn point. It can be the same as the managed world.

If it's empty or the world doesn't exist, `/cityregion` sends players to their home region instead.

#### `MaxDistanceFromSpawnToUseHomeRegion`

Set this to roughly the radius of your city, in blocks, so players can teleport out from anywhere inside it. With `0`, they can do so from anywhere in the city world.

### Spawn settings

| Setting | Default | Description |
|---|---|---|
| `NewPlayersSpawnInHomeRegion` | `true` | Send new players to the open region |
| `RespawnInHomeRegion` | `true` | Send players without a bed or respawn anchor to their home region when they die |
| `PreciseWorldSpawn` | `false` | Place new players exactly on the world spawn point. Only used when `NewPlayersSpawnInHomeRegion` is `false`. |

#### `NewPlayersSpawnInHomeRegion`

Turn this off if new players should start at the default spawn, for example to read instructions, or if another plugin handles the first login.

#### `RespawnInHomeRegion`

Turn this off to use the normal respawn location, or to let another plugin decide.

### Teleportation settings

| Setting | Default | Description |
|---|---|---|
| `AllowTeleportation` | `true` | Allow teleporting between regions |
| `TeleportFromAnywhere` | `false` | Allow teleporting without standing next to a post |
| `NewestRegionRequiresPermission` | `false` | Require `populationdensity.newestregion` for `/newestregion` |
| `LaunchAndDropPlayers` | `true` | Launch players into the air and drop them at their destination |
| `LaunchAndDropNewPlayers` | Same as `LaunchAndDropPlayers` | Drop new players into their first region |
| `TeleportAnimals` | `true` | Take animals the player has on a lead along. The player's own pets and horses always come along, unless they're sitting. |
| `TeleportVillagersInBoat` | `false` | Take nearby villagers in boats along |

#### `AllowTeleportation`

With `false`, players can only travel between the city and their own home region post. This keeps the feeling of an immense world, but makes it harder for friends who joined at different times to meet.

#### `TeleportFromAnywhere`

Players normally have to stand next to a post, so they can't teleport away from danger. Set this to `true` to remove that limit. It also overrides `AllowTeleportation: false`.

### Scan settings

| Setting | Default | Description |
|---|---|---|
| `AutomaticallyScanRegions` | `true` | Scan the open region at startup and at regular intervals |
| `HoursBetweenScans` | `6` | Hours between automatic scans |
| `AdvancedScanStrategy` | `false` | Use the advanced scan instead of the simple one |
| `MinimumWoodAvailableToPlaceNewPlayers` | `200` | Logs a region needs to stay open |
| `MinimumResourceScoreToPlaceNewPlayers` | `200` | Ore score a region needs to stay open |
| `DensityRatio` | `1.0` | How crowded a region may get before it closes |

#### `AutomaticallyScanRegions`

Scans load every chunk in the region, which is demanding on limited hardware. With `false`, you decide when to open a new region by running `/addregion`. That command still scans the new region, and opens further ones until it finds a suitable one.

#### `DensityRatio`

A region counts as crowded at 40,000 player blocks multiplied by this value, so `1.1` allows 10% more than `1.0`. It only affects when regions close from now on. It doesn't move players or reopen closed regions.

Leave it at `1.0` until a region has closed because of crowding. Then visit that region and decide whether you want future ones more or less dense. Change it by at most `0.2` at a time.

#### `AdvancedScanStrategy`

- **Simple scan (`false`):** counts every block that touches air. It puts less load on the server's CPU and memory.
- **Advanced scan (`true`):** starts from the sky and follows the air, so it only counts blocks players can reach without digging. It's more precise, but needs more CPU and memory.

**The simple scan is recommended on Minecraft 26.x and newer.** Servers that upgrade from an older plugin version keep the advanced scan until you change this to `false`.

### Player and login queue settings

| Setting | Default | Description |
|---|---|---|
| `MaxIdleMinutes` | `10` | Minutes between idle checks. `0` turns idle kicking off. |
| `LoginQueueEnabled` | `true` | Queue players when the server is full |
| `ReservedSlotsForAdministrators` | `1` | Extra player slots kept free for admins |
| `LoginQueueMessage` | Position in the queue | Message shown to queued players. Supports `%queuePosition%` and `%queueLength%`. |

#### `MaxIdleMinutes`

Players who have barely moved since the last check are kicked, but only when the server is almost full or lagging. Riding a minecart the whole time counts as idling. Players with `populationdensity.idle` are never kicked.

#### `ReservedSlotsForAdministrators`

Keeps slots free so admins can log in without kicking someone. The login queue always keeps one slot free, and this setting adds to it: with 20 slots and the default of `1`, regular players can fill 18.

To use these slots, players need `populationdensity.adminlogin` or a login priority of 100. The permission takes effect after they have logged out once.

### Post and name settings

| Setting | Default | Description |
|---|---|---|
| `BuildRegionPosts` | `true` | Build a post at the center of each region |
| `MinimumRegionPostY` | `62` | Lowest height for a post. Blocks below it aren't protected, and scans stop 20 blocks below it. |
| `PostProtectionDistance` | `2` | Protected distance around each post, in blocks |
| `KeepSpawnRegionPostLoaded` | `true` | Keep the open region's post loaded |
| `KeepAllRegionPostsLoaded` | `false` | Keep every region post loaded. Needs `KeepSpawnRegionPostLoaded: true`. |
| `Region Name List` | Built-in list | Names for new regions |
| `Maximum Region Name Length` | `10` | Longest allowed region name |

#### Post design

These take block names such as `GLOWSTONE`. If a name isn't valid, the plugin logs an error and uses the default. Don't use logs, leaves or plants: the plugin treats them as natural blocks, so players can break them and the post may be rebuilt in the wrong place.

| Setting | Default |
|---|---|
| `PostDesign.TopBlock` | `GLOWSTONE` |
| `PostDesign.MidTopBlock` | `GLOWSTONE` |
| `PostDesign.MidBottomBlock` | `GLOWSTONE` |
| `PostDesign.BottomBlock` | `GLOWSTONE` |
| `PostDesign.PlatformOuterRing` | `STONE_BRICKS` |
| `PostDesign.PlatformInnerRing` | `STONE_BRICKS` |

#### Signs

Each sign is a list of up to four lines. A sign with only empty lines isn't placed. `%regionName%` is replaced with the region's name on the top sign, and with the neighboring region's name on the side signs.

| Setting | Sign |
|---|---|
| `Signs.Top` | On top of the post |
| `Signs.Side` | On the sides of the post |
| `Signs.Instructions` | Teleport instructions |
| `CustomSigns.Main`, `.North`, `.South`, `.East`, `.West` | Your own text |

### Nature settings

| Setting | Default | Description |
|---|---|---|
| `GrassRegrows` | `true` | Regrow grass where animals spawn |
| `AnimalsRespawn` | `true` | Occasionally spawn animals along with monsters in the open region |
| `TreesRegrow` | `true` | Plant saplings that despawn on grass or dirt in the open region |

### Performance settings

| Setting | Default | Description |
|---|---|---|
| `ThinOvercrowdedAnimalsAndMonsters` | `true` | Remove animals, monsters, dropped items and empty boats while the server lags. See [below](#thinovercrowdedanimalsandmonsters). |
| `ThinOvercrowdedIronGolems` | `false` | Include iron golems |
| `Max Monsters Nearby For More To Spawn` | `2` | Stop monsters from spawning when more than this many are nearby. `-1` turns the limit off. |
| `Disable Monster Grinders When Lagging` | `true` | Limit monster spawners and grinders while the server lags |
| `Boot Idle Players When Lagging` | `true` | Kick idle players while the server lags, even if it isn't full |
| `Maximum Hoppers Per Chunk` | `10` | Hopper limit per chunk |
| `Abandoned Farm Animals Die` | `true` | Remove animals no player has interacted with for a few days |
| `Unused Minecarts Vanish` | `true` | Remove minecarts no player has used for a week, **including chest and hopper minecarts with their contents**. Minecarts with a name tag are kept. |
| `MarkRemovedAnimalLocationsWithShrubs` | `true` | Place a fern or dead bush where an animal was removed |
| `Remove Wild Skeletal Horses` | `true` | Remove skeleton horses that are unnamed, unsaddled and not in use |
| `Capture Spigot Timings When Lagging` | `false` | Run Spigot's `timings` command during long periods of lag |

#### `ThinOvercrowdedAnimalsAndMonsters`

Runs when the server drops to 16 TPS or has lagged for about five minutes, and when someone uses `/thinentities`. In each chunk it removes:

- **Animals** that are too crowded, and **any animal without a torch or other light source nearby**, even a single one in daylight
- **Monsters** beyond the first two, and those standing on blocks where monsters don't usually spawn
- **Dropped items, experience orbs and empty boats** above a fixed limit

Tamed animals and anything with a name tag are kept. Light up your farms so their animals are safe.

## FAQ

### Why use PopulationDensity?

Busy public servers share a problem: there is only one spawn point. After about 20 players have started there, the resources are gone and the surface is covered with builds. New players struggle to find a place to live, and some give up. Those who do find one are often alone, because everyone else went a different way.

PopulationDensity sends new players to a region with plenty of resources until it gets crowded, then moves on. They can start surviving right away, next to other active players.

### Why not use another solution?

| Solution | Drawback |
|---|---|
| **Spawn hub with portals** | Every portal destination eventually has the same problem as the original spawn. Admins keep adding portals, and new players have to learn how they work. |
| **Random teleport** | Provides space and resources, but spreads players so far apart that they end up alone. |
| **One shared wilderness teleport** | Keeps new players together, but they need another command to get home after dying, and admins have to keep moving the location. |
| **Resetting the world** | Works for players who come and go, but deletes the builds of your most loyal players. |

With PopulationDensity, players need little or no explanation, the open region moves by itself, and old builds can stay.

### Can I change the size of regions?

No. Changing it would shift every existing region, move the region posts and cut some players off from their builds.

The size is also deliberate. A region is about as far as you can see from above the trees: large enough to explore, small enough to visit neighbors on foot.

### What happens to players when their region closes?

Nothing changes for them. They keep their home and can use what's left in the region. If resources run low or neighbors leave, they can move to another region with `/movein`.

### Can I suggest region names?

Yes, and you can also set your own with `Region Name List` in the [configuration](#post-and-name-settings).
