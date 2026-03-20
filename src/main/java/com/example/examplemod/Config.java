// Config.java
package com.example.examplemod;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraft.core.BlockPos;

import java.util.ArrayList;
import java.util.List;

public class Config {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final List<BlockPos> cameraPositions = new ArrayList<>();

    static {
        BUILDER.comment("Vista Ships Camera Config");

        BUILDER.push("cameras");
        // Example: we can add default positions here
        cameraPositions.add(new BlockPos(0, 64, 0));
        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    public static void register(ModConfig.Type type) {
        // Forge will automatically load SPEC
    }
}