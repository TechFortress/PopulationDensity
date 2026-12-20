package me.ryanhamshire.PopulationDensity;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.bukkit.Material;

public abstract class AbstractScanRegionTask extends Thread
{

    final static Set<Material> Not_Placed_By_Player_Material = new HashSet<>(Arrays.asList(
            Material.STONE,
            Material.DEEPSLATE,
            Material.COPPER_ORE,
            Material.WATER,
            Material.LAVA,
            Material.CACTUS,
            Material.DIRT,
            Material.GRAVEL,
            Material.SUSPICIOUS_GRAVEL,
            Material.RED_MUSHROOM_BLOCK,
            Material.BROWN_MUSHROOM_BLOCK,
            Material.ICE,
            Material.OBSIDIAN,
            Material.MANGROVE_ROOTS,
            Material.SAND,
            Material.SUSPICIOUS_SAND,
            Material.SANDSTONE,
            Material.RED_SANDSTONE,
            Material.SNOW,
            Material.VINE,
            Material.LILY_PAD,
            Material.MOSSY_COBBLESTONE,
            Material.CLAY,
            Material.SUGAR_CANE,
            Material.PACKED_ICE,
            Material.BLUE_ICE,
            Material.GRASS_BLOCK,
            Material.WHITE_TERRACOTTA,
            Material.ORANGE_TERRACOTTA,
            Material.MAGENTA_TERRACOTTA,
            Material.LIGHT_BLUE_TERRACOTTA,
            Material.YELLOW_TERRACOTTA,
            Material.LIME_TERRACOTTA,
            Material.PINK_TERRACOTTA,
            Material.GRAY_TERRACOTTA,
            Material.LIGHT_GRAY_TERRACOTTA,
            Material.CYAN_TERRACOTTA,
            Material.PURPLE_TERRACOTTA,
            Material.BLUE_TERRACOTTA,
            Material.BROWN_TERRACOTTA,
            Material.GREEN_TERRACOTTA,
            Material.RED_TERRACOTTA,
            Material.BLACK_TERRACOTTA,
            Material.TERRACOTTA,
            Material.GRANITE,
            Material.DIORITE,
            Material.ANDESITE,
            Material.CALCITE,
            Material.COARSE_DIRT,
            Material.ROOTED_DIRT,
            Material.MOSS_BLOCK,
            Material.MOSS_CARPET,
            Material.MUD,
            Material.PODZOL,
            Material.BEDROCK,
            Material.SEAGRASS,
            Material.TALL_SEAGRASS,
            Material.SEA_PICKLE,
            Material.TUBE_CORAL,
            Material.BRAIN_CORAL,
            Material.BUBBLE_CORAL,
            Material.FIRE_CORAL,
            Material.HORN_CORAL,
            Material.TUBE_CORAL_BLOCK,
            Material.BRAIN_CORAL_BLOCK,
            Material.BUBBLE_CORAL_BLOCK,
            Material.FIRE_CORAL_BLOCK,
            Material.HORN_CORAL_BLOCK,
            Material.TUBE_CORAL_FAN,
            Material.BRAIN_CORAL_FAN,
            Material.BUBBLE_CORAL_FAN,
            Material.FIRE_CORAL_FAN,
            Material.HORN_CORAL_FAN,
            Material.BEE_NEST,
            Material.SCULK,
            Material.SCULK_CATALYST,
            Material.SCULK_SENSOR,
            Material.SCULK_SHRIEKER,
            Material.SCULK_VEIN,
            Material.GLOW_LICHEN,
            Material.KELP,
            Material.KELP_PLANT,
            Material.INFESTED_STONE,
            Material.DRIPSTONE_BLOCK,
            Material.POINTED_DRIPSTONE,
            Material.BAMBOO,
            Material.CAVE_VINES_PLANT,
            Material.PALE_MOSS_BLOCK,
            Material.CREAKING_HEART,
            Material.CINNABAR,
            Material.SULFUR,
            Material.POTENT_SULFUR,
            Material.SULFUR_SPIKE));

    static
    {
        Not_Placed_By_Player_Material.addAll(NaturalBlocks.LEAVES);
        Not_Placed_By_Player_Material.addAll(NaturalBlocks.PLANTS);
    }

    public abstract void execute();
}
