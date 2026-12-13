package com.carmelosantana.glutenfreebread.listeners;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.bukkit.NamespacedKey;
import org.junit.jupiter.api.Test;

class CraftPermissionListenerTest {

    @Test
    void recognisesThisPluginsBreadRecipeKeys() {
        assertTrue(CraftPermissionListener.isBreadRecipeKey(
            new NamespacedKey("glutenfreebread", "gluten_free_bread_recipe_plain"), "glutenfreebread"));
    }

    @Test
    void ignoresVanillaAndOtherPluginRecipes() {
        assertFalse(CraftPermissionListener.isBreadRecipeKey(new NamespacedKey("minecraft", "bread"), "glutenfreebread"));
        assertFalse(CraftPermissionListener.isBreadRecipeKey(
            new NamespacedKey("other", "gluten_free_bread_recipe_plain"), "glutenfreebread"));
        assertFalse(CraftPermissionListener.isBreadRecipeKey(null, "glutenfreebread"));
    }
}
