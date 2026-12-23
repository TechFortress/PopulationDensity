package me.ryanhamshire.PopulationDensity;

import org.bukkit.Material;

import java.util.Set;

//naturally generated block groups shared by several features; add new wood types and plants here
final class NaturalBlocks
{
    static final Set<Material> LOGS = Set.of(
            Material.OAK_LOG,
            Material.SPRUCE_LOG,
            Material.BIRCH_LOG,
            Material.JUNGLE_LOG,
            Material.ACACIA_LOG,
            Material.DARK_OAK_LOG,
            Material.CHERRY_LOG,
            Material.MANGROVE_LOG,
            Material.PALE_OAK_LOG,
            Material.POPLAR_LOG
    );

    static final Set<Material> LEAVES = Set.of(
            Material.OAK_LEAVES,
            Material.SPRUCE_LEAVES,
            Material.BIRCH_LEAVES,
            Material.JUNGLE_LEAVES,
            Material.ACACIA_LEAVES,
            Material.DARK_OAK_LEAVES,
            Material.CHERRY_LEAVES,
            Material.MANGROVE_LEAVES,
            Material.AZALEA_LEAVES,
            Material.FLOWERING_AZALEA_LEAVES,
            Material.PALE_OAK_LEAVES,
            Material.RED_POPLAR_LEAVES,
            Material.ORANGE_POPLAR_LEAVES,
            Material.YELLOW_POPLAR_LEAVES
    );

    //small plants: grasses, bushes, flowers, mushrooms, pale moss
    static final Set<Material> PLANTS = Set.of(
            Material.SHORT_GRASS,
            Material.TALL_GRASS,
            Material.SHORT_DRY_GRASS,
            Material.TALL_DRY_GRASS,
            Material.FERN,
            Material.LARGE_FERN,
            Material.DEAD_BUSH,
            Material.BUSH,
            Material.FIREFLY_BUSH,
            Material.RED_SHRUB,
            Material.LEAF_LITTER,
            Material.PALE_MOSS_CARPET,
            Material.PALE_HANGING_MOSS,
            Material.PINK_PETALS,
            Material.WILDFLOWERS,
            Material.DANDELION,
            Material.POPPY,
            Material.BLUE_ORCHID,
            Material.ALLIUM,
            Material.AZURE_BLUET,
            Material.RED_TULIP,
            Material.ORANGE_TULIP,
            Material.WHITE_TULIP,
            Material.PINK_TULIP,
            Material.OXEYE_DAISY,
            Material.CORNFLOWER,
            Material.LILY_OF_THE_VALLEY,
            Material.OPEN_EYEBLOSSOM,
            Material.CLOSED_EYEBLOSSOM,
            Material.CACTUS_FLOWER,
            Material.SUNFLOWER,
            Material.LILAC,
            Material.ROSE_BUSH,
            Material.PEONY,
            Material.BROWN_MUSHROOM,
            Material.RED_MUSHROOM,
            Material.SHELF_MUSHROOM
    );

    private NaturalBlocks() {}
}
