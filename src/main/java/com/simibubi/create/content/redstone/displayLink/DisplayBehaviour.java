package com.simibubi.create.content.redstone.displayLink;

import net.minecraft.network.chat.Component;

/**
 * Compatibility stub for TARDIS Refined 2.1.6 with Create 6.x
 * 
 * This stub replaces the old DisplayBehaviour interface that was removed in Create 6.x.
 * TARDIS Refined 2.1.6 references this class, so we provide a stub to prevent ClassNotFound errors.
 * 
 * NOTE: This is a shim - actual Create 6.x compatibility should use DisplaySource API instead.
 * See: com.simibubi.create.api.behaviour.display.DisplaySource
 */
public interface DisplayBehaviour {
    /**
     * Stub method to prevent NoClassDefFoundError
     * The actual implementation is deprecated and not used in Create 6.x
     */
    default Component provideName() {
        return Component.literal("(Deprecated - Create 6.x)");
    }
}
