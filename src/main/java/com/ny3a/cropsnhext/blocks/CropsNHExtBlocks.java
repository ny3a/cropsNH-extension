package com.ny3a.cropsnhext.blocks;

import cpw.mods.fml.common.registry.GameRegistry;

/**
 * Registers the blocks added by this addon.
 */
public final class CropsNHExtBlocks {

    public static final BlockInfinityCatalyst blockInfinityCatalyst = new BlockInfinityCatalyst();

    private CropsNHExtBlocks() {}

    public static void init() {
        GameRegistry.registerBlock(blockInfinityCatalyst, BlockInfinityCatalyst.NAME);
    }
}
