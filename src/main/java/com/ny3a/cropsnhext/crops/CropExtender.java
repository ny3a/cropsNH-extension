package com.ny3a.cropsnhext.crops;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.BlockWithMeta;
import com.gtnewhorizon.cropsnh.api.CropsNHCrops;
import com.gtnewhorizon.cropsnh.api.ICropCard;
import com.gtnewhorizon.cropsnh.farming.mutation.CropMutation;
import com.gtnewhorizon.cropsnh.farming.registries.CropRegistry;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.farming.requirements.breeding.MachineBreedingCatalystRequirement;
import com.ny3a.cropsnhext.CropsNHExt;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.Mods;

/**
 * Registers all crops of this addon plus their deterministic breeding recipes.
 * Runs after the built-in parents and mutations exist, before machine recipes are generated.
 */
public final class CropExtender {

    private static final int BREEDING_BLOCK_COUNT = 64;

    private CropExtender() {}

    public static void register() {
        Block bedrockiumBlock = GameRegistry.findBlock(Mods.ModIDs.EXTRA_UTILITIES, "block_bedrockium");
        Block catalystBlock = CropsNHExtBlocks.blockInfinityCatalyst;

        // CropsNH assigns numeric IDs in registration order.
        ICropCard neutronium = register(NEUTRONIUM);
        ICropCard cosmicNeutronium = register(COSMIC_NEUTRONIUM);
        ICropCard infinityCatalyst = register(INFINITY_CATALYST, catalystBlock);
        ICropCard infinity = register(INFINITY);
        ICropCard draconium = register(DRACONIUM);
        ICropCard awakenedDraconium = register(AWAKENED_DRACONIUM);
        ICropCard bedrockium = register(BEDROCKIUM, bedrockiumBlock);

        registerBreeding(neutronium, CropsNHCrops.Diareed, CropsNHCrops.Iridine, blocks("blockNeutronium"));
        registerBreeding(draconium, CropsNHCrops.Iridine, CropsNHCrops.Platina, blocks("blockDraconium"));
        registerBreeding(awakenedDraconium, draconium, CropsNHCrops.GodOfThunder, blocks("blockDraconiumAwakened"));
        registerBreeding(infinityCatalyst, cosmicNeutronium, neutronium, blocks(catalystBlock, 0));

        Block avaritiaResource = GameRegistry.findBlock(Mods.ModIDs.AVARITIA, "Resource_Block");
        if (avaritiaResource != null) {
            registerBreeding(cosmicNeutronium, neutronium, CropsNHCrops.Stargatium, blocks(avaritiaResource, 0));
            registerBreeding(infinity, cosmicNeutronium, infinityCatalyst, blocks(avaritiaResource, 1));
        }

        if (bedrockiumBlock != null) {
            registerBreeding(bedrockium, CropsNHCrops.Diareed, CropsNHCrops.StoneLily, blocks(bedrockiumBlock, 0));
        }
    }

    private static MachineBreedingCatalystRequirement blocks(String oreDict) {
        return new MachineBreedingCatalystRequirement().addOreDict(oreDict, BREEDING_BLOCK_COUNT);
    }

    private static MachineBreedingCatalystRequirement blocks(Block block, int meta) {
        return new MachineBreedingCatalystRequirement().addItem(new ItemStack(block, BREEDING_BLOCK_COUNT, meta));
    }

    private static void registerBreeding(ICropCard output, ICropCard parent1, ICropCard parent2,
        MachineBreedingCatalystRequirement blockCost) {
        new CropMutation(output, parent1, parent2).machineOnly()
            .removeExistingSubSoilRequirements()
            .addRequirement(blockCost)
            .register();
    }

    private static ICropCard register(CropType type) {
        return register(type, null);
    }

    private static ICropCard register(CropType type, Block extraSubSoil) {
        SubSoilRequirement subSoil = SubSoilRequirement.get(CropsNHExt.MODID + ":" + type.id + "Under")
            .addMaterial(type.material);
        if (extraSubSoil != null) subSoil.addBlock(new BlockWithMeta(extraSubSoil));
        ICropCard crop = new MineralCrop(type, subSoil);
        CropRegistry.instance.register(crop);
        return crop;
    }
}
