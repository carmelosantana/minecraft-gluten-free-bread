package com.carmelosantana.glutenfreebread.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.CraftItemEvent;
import org.bukkit.event.inventory.PrepareItemCraftEvent;
import org.bukkit.inventory.Recipe;
import org.bukkit.plugin.Plugin;

/**
 * Enforces the {@code glutenfreebread.craft} permission on this plugin's recipes.
 */
public class CraftPermissionListener implements Listener {

    public static final String CRAFT_PERMISSION = "glutenfreebread.craft";
    static final String RECIPE_KEY_PREFIX = "gluten_free_bread_recipe_";

    private final String namespace;

    public CraftPermissionListener(Plugin plugin) {
        this.namespace = plugin.getName().toLowerCase();
    }

    /** True when the key belongs to one of this plugin's bread recipes. */
    static boolean isBreadRecipeKey(NamespacedKey key, String namespace) {
        return key != null
            && key.getNamespace().equals(namespace)
            && key.getKey().startsWith(RECIPE_KEY_PREFIX);
    }

    private boolean isBreadRecipe(Recipe recipe) {
        return recipe instanceof org.bukkit.Keyed keyed && isBreadRecipeKey(keyed.getKey(), namespace);
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onPrepareCraft(PrepareItemCraftEvent event) {
        Recipe recipe = event.getRecipe();
        if (recipe == null || !isBreadRecipe(recipe)) {
            return;
        }
        for (HumanEntity viewer : event.getViewers()) {
            if (!viewer.hasPermission(CRAFT_PERMISSION)) {
                event.getInventory().setResult(null);
                return;
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onCraft(CraftItemEvent event) {
        if (!isBreadRecipe(event.getRecipe())) {
            return;
        }
        HumanEntity who = event.getWhoClicked();
        if (!who.hasPermission(CRAFT_PERMISSION)) {
            event.setCancelled(true);
            who.sendMessage(Component.text("You don't have permission to craft gluten-free bread!", NamedTextColor.RED));
        }
    }
}
