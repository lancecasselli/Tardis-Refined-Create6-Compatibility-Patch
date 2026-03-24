package com.simibubi.create.content.redstone.displayLink;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * Compatibility stub for TARDIS Refined 2.1.6 with Create 6.x
 * 
 * TARDIS Refined tries to access the old AllDisplayBehaviours registry.
 * This stub provides the methods it expects.
 */
public class AllDisplayBehaviours {
    
    /**
     * Stub for TARDIS Refined's registration call
     */
    public static DisplayBehaviour register(ResourceLocation id, DisplayBehaviour behaviour) {
        return behaviour;
    }
    
    /**
     * Stub for assigning behaviours to block entities
     */
    public static void assignBlockEntity(DisplayBehaviour behaviour, BlockEntityType<?> type) {
        // Stub - no-op in compatibility mode
    }
}
