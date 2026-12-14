package com.ny3a.cropsnhext.crops;

import java.awt.Color;

import net.minecraftforge.common.BiomeDictionary;

import com.gtnewhorizon.cropsnh.api.IPlantRenderShape;
import com.gtnewhorizon.cropsnh.api.ISeedShape;
import com.gtnewhorizon.cropsnh.api.ISoilList;
import com.gtnewhorizon.cropsnh.api.PlantRenderShape;
import com.gtnewhorizon.cropsnh.api.SeedShape;
import com.gtnewhorizon.cropsnh.crops.abstracts.NHCropCard;
import com.gtnewhorizon.cropsnh.farming.requirements.SubSoilRequirement;
import com.gtnewhorizon.cropsnh.farming.requirements.growth.MachineOnlyGrowthRequirement;
import com.ny3a.cropsnhext.CropsNHExt;
import com.ny3a.cropsnhext.config.CropsNHExtConfig;
import com.ny3a.cropsnhext.init.CropsNHExtItems;

final class MineralCrop extends NHCropCard {

    private final CropType type;
    private final int growthDuration;

    MineralCrop(CropType type, SubSoilRequirement subSoil) {
        super(type.id, new Color(type.primaryColor), new Color(type.secondaryColor));
        this.type = type;
        this.growthDuration = CropsNHExtConfig.getGrowthDuration(type);
        addLikedBiomes(BiomeDictionary.Type.END, BiomeDictionary.Type.DRY);
        addDrop(CropsNHExtItems.flowers(type, 1), 10_000);
        addSubSoilRequirement(subSoil);
        addGrowthRequirement(new MachineOnlyGrowthRequirement());
        addDuplicationCatalyst("dust" + type.material.mName, 1);
    }

    @Override
    public int getTier() {
        return 15;
    }

    @Override
    public int getMachineBreedingRecipeTier() {
        return type.breedingTier;
    }

    @Override
    public int getMinSeedBedTier() {
        return type.seedBedTier;
    }

    @Override
    public ISoilList getSoilTypes() {
        return type.soil;
    }

    @Override
    public int getGrowthDuration() {
        return growthDuration;
    }

    @Override
    public String getCreator() {
        return "ny3a";
    }

    @Override
    public ISeedShape getSeedShape() {
        return SeedShape.magic;
    }

    @Override
    public IPlantRenderShape getRenderShape() {
        return PlantRenderShape.X;
    }

    @Override
    public boolean isSeedEnchanted() {
        return true;
    }

    @Override
    protected String getBaseTexturePath() {
        return CropsNHExt.MODID + ":crops/" + internalId + "/";
    }
}
