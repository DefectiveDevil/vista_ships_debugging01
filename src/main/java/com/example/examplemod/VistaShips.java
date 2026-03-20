package com.example.examplemod;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.TickEvent.LevelTickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

/**
 * VistaShips Mod
 * Cameras with IDs, relative positions, and TV output
 */
@Mod("vista_vs_compat")
public class VistaShips {

    // Store camera positions relative to ship origin
    private final List<BlockPos> cameraPositions = new ArrayList<>();

    public VistaShips() {
        // Register event listener
        MinecraftForge.EVENT_BUS.register(this);
    }

    /**
     * Tick logic for updating cameras.
     * Only runs if a ship is detected at the world position.
     */
    @SubscribeEvent
    public void onLevelTick(LevelTickEvent event) {
        Level world = event.level;

        if (world.isClientSide) return;

        // Example ship detection (replace with your own logic)
        boolean shipPresent = detectShipAtWorld(world);
        if (!shipPresent) return;

        updateCameras(world);
    }

    /** Fake ship detection logic */
    private static boolean detectShipAtWorld(Level world) {
        // Implement actual ship detection or VS ship check
        return true; // Always run for now
    }

    /** Update all cameras relative to their ship */
    private void updateCameras(Level world) {
        for (BlockPos relPos : cameraPositions) {
            BlockPos worldPos = worldPositionFromShip(relPos);

            BlockEntity tile = world.getBlockEntity(worldPos);
            if (tile == null) continue;

            // Add your camera update logic here
            updateCameraTile(tile, worldPos);
        }
    }

    /** Translate relative camera position to world position */
    private BlockPos worldPositionFromShip(BlockPos relative) {
        // Replace this with actual ship origin logic
        int shipX = 0, shipY = 64, shipZ = 0;
        return new BlockPos(
                shipX + relative.getX(),
                shipY + relative.getY(),
                shipZ + relative.getZ()
        );
    }

    /** Update a camera tile entity */
    private void updateCameraTile(BlockEntity tile, BlockPos worldPos) {
        // Here you can manipulate the BlockEntity fields (like position for smooth camera movement)
        // Example: just mark it changed
        tile.setChanged();
    }

    /** Add a camera to a ship at a relative position */
    public void addCamera(BlockPos relative) {
        cameraPositions.add(relative);
    }

    /** Remove a camera from a ship */
    public void removeCamera(BlockPos relative) {
        cameraPositions.remove(relative);
    }

}