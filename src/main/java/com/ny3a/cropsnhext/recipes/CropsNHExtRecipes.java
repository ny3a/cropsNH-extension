package com.ny3a.cropsnhext.recipes;

import static com.ny3a.cropsnhext.crops.CropType.AWAKENED_DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.BEDROCKIUM;
import static com.ny3a.cropsnhext.crops.CropType.COSMIC_NEUTRONIUM;
import static com.ny3a.cropsnhext.crops.CropType.DRACONIUM;
import static com.ny3a.cropsnhext.crops.CropType.INFINITY_CATALYST;
import static com.ny3a.cropsnhext.crops.CropType.NEUTRONIUM;
import static com.ny3a.cropsnhext.init.CropsNHExtItems.flowers;
import static gregtech.api.recipe.RecipeMaps.multiblockChemicalReactorRecipes;
import static gregtech.api.util.GTRecipeBuilder.SECONDS;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.gtnewhorizon.cropsnh.api.CropsNHItemList;
import com.ny3a.cropsnhext.blocks.CropsNHExtBlocks;
import com.ny3a.cropsnhext.crops.CropType;

import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.registry.GameRegistry;
import gregtech.api.enums.GTValues;
import gregtech.api.enums.Materials;
import gregtech.api.enums.Mods;
import gregtech.api.enums.TierEU;
import gregtech.api.recipe.RecipeMap;
import gregtech.api.recipe.RecipeMaps;
import gregtech.api.util.GTRecipeBuilder;

public final class CropsNHExtRecipes {

    private CropsNHExtRecipes() {}

    public static void register() {
        Item dragonHeart = GameRegistry.findItem(Mods.ModIDs.DRACONIC_EVOLUTION, "dragonHeart");
        registerChemicalReactor(dragonHeart);
        GTValues.RA.stdBuilder()
            .itemInputs(Materials.InfinityCatalyst.getIngots(9))
            .itemOutputs(new ItemStack(CropsNHExtBlocks.blockInfinityCatalyst))
            .duration(196)
            .eut(TierEU.RECIPE_UV)
            .addTo(RecipeMaps.compressorRecipes);
        PlasmaForgeRecipes.register();
        if (Loader.isModLoaded("sciencenotleisure")) {
            ShallowChemicalCouplingRecipes.register(dragonHeart);
        }
    }

    private static void registerChemicalReactor(Item dragonHeart) {
        addMoltenPair(NEUTRONIUM);
        addMoltenPair(COSMIC_NEUTRONIUM);
        addBoostedPair(INFINITY_CATALYST, CropsNHItemList.spaceFlower.get(1), TierEU.RECIPE_LuV, TierEU.RECIPE_ZPM);
        addBoostedPair(DRACONIUM, new ItemStack(Blocks.dragon_egg, 0), TierEU.RECIPE_IV, TierEU.RECIPE_LuV);
        if (dragonHeart != null) {
            addBoostedPair(AWAKENED_DRACONIUM, new ItemStack(dragonHeart, 0), TierEU.RECIPE_LuV, TierEU.RECIPE_ZPM);
        } else {
            dust(AWAKENED_DRACONIUM, TierEU.RECIPE_LuV).addTo(multiblockChemicalReactorRecipes);
        }
        dust(BEDROCKIUM, TierEU.RECIPE_IV).addTo(multiblockChemicalReactorRecipes);
    }

    // Both machines use the same circuit settings for each pair of flower recipes.
    static void registerMoltenPair(RecipeMap<?> map, GTRecipeBuilder dust, GTRecipeBuilder molten) {
        dust.circuit(1)
            .addTo(map);
        molten.circuit(24)
            .addTo(map);
    }

    static void registerBoostedPair(RecipeMap<?> map, GTRecipeBuilder dust, GTRecipeBuilder boosted) {
        dust.circuit(2)
            .addTo(map);
        boosted.circuit(1)
            .addTo(map);
    }

    private static void addMoltenPair(CropType crop) {
        GTRecipeBuilder molten = GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4))
            .fluidInputs(Materials.PhthalicAcid.getFluid(4000))
            .fluidOutputs(crop.material.getMolten(1152))
            .duration(10 * SECONDS)
            .eut(TierEU.RECIPE_UHV);
        registerMoltenPair(multiblockChemicalReactorRecipes, dust(crop, TierEU.RECIPE_LuV), molten);
    }

    private static void addBoostedPair(CropType crop, ItemStack extraInput, long baseEut, long boostedEut) {
        GTRecipeBuilder boosted = GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4), extraInput)
            .fluidInputs(Materials.PhthalicAcid.getFluid(2000))
            .itemOutputs(crop.material.getDust(32))
            .duration(5 * SECONDS)
            .eut(boostedEut);
        registerBoostedPair(multiblockChemicalReactorRecipes, dust(crop, baseEut), boosted);
    }

    private static GTRecipeBuilder dust(CropType crop, long eut) {
        return GTValues.RA.stdBuilder()
            .itemInputs(flowers(crop, 4))
            .fluidInputs(Materials.PhthalicAcid.getFluid(2000))
            .itemOutputs(crop.material.getDust(8))
            .duration(10 * SECONDS)
            .eut(eut);
    }
}
