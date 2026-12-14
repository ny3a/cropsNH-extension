package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY;
import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static gregtech.api.util.GTRecipeConstants.COIL_HEAT;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.recipe.RecipeMaps;
import gregtech.api.util.GTRecipeBuilder;
import gregtech.api.util.GTUtility;

final class PlasmaForgeRecipes {

    private PlasmaForgeRecipes() {}

    static void register() {
        Item resource = GameRegistry.findItem(Mods.ModIDs.AVARITIA, "Resource");
        ItemStack catalyst = resource == null ? Materials.InfinityCatalyst.getDust(1) : new ItemStack(resource, 1, 5);

        infinity(GTUtility.copyAmount(4, catalyst), Materials.ExcitedDTSC.getFluid(9667), 19_334, 73_728).circuit(3)
            .duration(625)
            .eut(819_200_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(GTUtility.copyAmount(2, catalyst), Materials.ExcitedDTEC.getFluid(22_307), 22_307, 36_864).circuit(3)
            .duration(1250)
            .eut(409_600_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(catalyst.copy(), Materials.ExcitedDTRC.getFluid(50_092), 25_046, 18_432).circuit(2)
            .duration(2500)
            .eut(204_800_000)
            .metadata(COIL_HEAT, 12_600)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        infinity(catalyst.copy(), Materials.ExcitedDTRC.getFluid(782), 391, 288).circuit(3)
            .duration(19)
            .eut(3_200_000)
            .metadata(COIL_HEAT, 10_800)
            .addTo(RecipeMaps.plasmaForgeRecipes);

        cosmicNeutronium(Materials.ExcitedDTEC.getFluid(889), 889, 589_824).duration(106)
            .eut(409_600_000)
            .metadata(COIL_HEAT, 13_500)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTRC.getFluid(2108), 1054, 294_912).duration(213)
            .eut(204_800_000)
            .metadata(COIL_HEAT, 12_600)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTPC.getFluid(4886), 1221, 147_456).duration(427)
            .eut(102_400_000)
            .metadata(COIL_HEAT, 11_700)
            .addTo(RecipeMaps.plasmaForgeRecipes);
        cosmicNeutronium(Materials.ExcitedDTCC.getFluid(12_486), 1560, 73_728).duration(854)
            .eut(51_200_000)
            .metadata(COIL_HEAT, 10_800)
            .addTo(RecipeMaps.plasmaForgeRecipes);
    }

    private static GTRecipeBuilder infinity(ItemStack catalyst, FluidStack excited, int residue, int molten) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(INFINITY, 1), catalyst)
            .fluidInputs(excited)
            .fluidOutputs(Materials.DTR.getFluid(residue), Materials.Infinity.getMolten(molten));
    }

    private static GTRecipeBuilder cosmicNeutronium(FluidStack excited, int residue, int copper) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(COSMIC_NEUTRONIUM, 1))
            .fluidInputs(excited, Materials.Copper.getMolten(copper))
            .fluidOutputs(Materials.DTR.getFluid(residue), Materials.CosmicNeutronium.getMolten(2 * copper))
            .circuit(1);
    }
}
