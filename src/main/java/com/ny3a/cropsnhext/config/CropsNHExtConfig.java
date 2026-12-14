package com.ny3a.cropsnhext.config;

import java.io.File;
import java.util.EnumMap;

import net.minecraftforge.common.config.Configuration;

import com.ny3a.cropsnhext.crops.CropType;

public final class CropsNHExtConfig {

    private static final EnumMap<CropType, Integer> GROWTH = new EnumMap<>(CropType.class);

    private CropsNHExtConfig() {}

    public static void load(File file) {
        Configuration config = new Configuration(file);
        config
            .setCategoryComment("debug", "Growth points (tick duration) for each custom crop. Higher = slower growth.");
        for (CropType crop : CropType.values()) {
            GROWTH.put(
                crop,
                config.get("debug", crop.id, crop.defaultGrowth)
                    .getInt());
        }
        if (config.hasChanged()) config.save();
    }

    public static int getGrowthDuration(CropType crop) {
        return GROWTH.get(crop);
    }
}
