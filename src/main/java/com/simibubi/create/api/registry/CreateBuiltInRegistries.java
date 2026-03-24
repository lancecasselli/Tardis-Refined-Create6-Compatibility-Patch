package com.simibubi.create.api.registry;

import java.util.HashMap;
import java.util.Map;

/**
 * Compatibility stub for TARDIS Refined 2.1.6 with Create 6.x
 * 
 * This stub provides the old registry interface that TARDIS Refined expects.
 * Actual Create 6.x uses a different registry system.
 */
public class CreateBuiltInRegistries {
    // Stub registry - prevents errors when TARDIS Refined tries to access this
    public static final Object DISPLAY_SOURCE = new Object() {
        private Map<Object, Object> registry = new HashMap<>();
        
        @Override
        public String toString() {
            return "CreateBuiltInRegistries.DISPLAY_SOURCE (stub)";
        }
    };
}
