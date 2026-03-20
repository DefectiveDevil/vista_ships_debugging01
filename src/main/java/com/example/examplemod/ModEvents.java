package com.example.examplemod;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.common.ForgeConfigSpec.ConfigValue;
import net.minecraftforge.fml.config.ModConfig;

import java.util.ArrayList;
import java.util.List;

class Config {

    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final List<String> DEFAULT_CAMERAS = new ArrayList<>();
    public static final ConfigValue<List<BlockPos>> CAMERA_POSITIONS;

    static {
        CAMERA_POSITIONS = BUILDER.comment("Camera positions for ships")
                .defineList("cameraPositions", DEFAULT_CAMERAS, o -> o instanceof BlockPos);
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();

}