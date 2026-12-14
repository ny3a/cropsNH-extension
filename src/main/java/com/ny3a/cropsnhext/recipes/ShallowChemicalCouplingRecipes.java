package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;
import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static com.ny3a.cropsnhext.recipes.CropsNHExtRecipes.registerBoostedPair;
import static com.ny3a.cropsnhext.recipes.CropsNHExtRecipes.registerMoltenPair;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;
import static gregtech.api.util.GTRecipeConstants.COIL_HEAT;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;
import com.ny3a.cropsnhext.crops.CropType;

import gregtech.api.enums.GTValues;
import gregtech.api.enums.TierEU;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.util.GTRecipeBuilder;

final class ShallowChemicalCouplingRecipes {

    private static final int NAQUADAH_ALLOY_HEAT = 8000;
    private static final int AWAKENED_DRACONIUM_HEAT = 10800;

    private ShallowChemicalCouplingRecipes() {}

    static void register(Item dragonHeart) {
        RecipeMap<?> map = RecipeMap.ALL_RECIPE_MAPS.get("gtnl.recipe.shallow_chemical_coupling");
        addMoltenPair(map, NEUTRONIUM, TierEU.RECIPE_ZPM, NAQUADAH_ALLOY_HEAT);
        addMoltenPair(map, COSMIC_NEUTRONIUM, TierEU.RECIPE_UHV, AWAKENED_DRACONIUM_HEAT);

        addBoostedPair(map, INFINITY_CATALYST, CropsNHItemList.spaceFlower.get(1), 10, TierEU.RECIPE_LuV);
        addBoostedPair(map, DRACONIUM, new ItemStack(Blocks.dragon_egg, 0), 5, TierEU.RECIPE_LuV);
        if (dragonHeart != null) {
            addBoostedPair(map, AWAKENED_DRACONIUM, new ItemStack(dragonHeart, 0), 5, TierEU.RECIPE_ZPM);
        } else {
            dust(AWAKENED_DRACONIUM, 5).addTo(map);
        }
        dust(BEDROCKIUM, 5).addTo(map);
    }

    private static GTRecipeBuilder dust(CropType crop, int seconds) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4))
            .itemOutputs(crop.material.getDust(12))
            .duration(seconds * SECONDS)
            .eut(TierEU.RECIPE_LuV)
            .metadata(COIL_HEAT, NAQUADAH_ALLOY_HEAT);
    }

    private static void addMoltenPair(RecipeMap<?> map, CropType crop, long eut, int heat) {
        GTRecipeBuilder molten = GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4))
            .fluidOutputs(crop.material.getMolten(1728))
            .duration(10 * SECONDS)
            .eut(eut)
            .metadata(COIL_HEAT, heat);
        registerMoltenPair(map, dust(crop, 10), molten);
    }

    private static void addBoostedPair(RecipeMap<?> map, CropType crop, ItemStack extraInput, int seconds, long eut) {
        GTRecipeBuilder boosted = GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4), extraInput)
            .itemOutputs(crop.material.getDust(48))
            .duration(seconds * SECONDS)
            .eut(eut)
            .metadata(COIL_HEAT, NAQUADAH_ALLOY_HEAT);
        registerBoostedPair(map, dust(crop, seconds), boosted);
    }
}
