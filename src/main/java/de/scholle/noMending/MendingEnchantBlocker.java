package de.scholle.noMending;

import de.scholle.noMending.NoMending;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.enchantment.EnchantItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;

public class MendingEnchantBlocker implements Listener {

    private final NoMending plugin;

    public MendingEnchantBlocker(NoMending plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEnchantItem(EnchantItemEvent event) {
        boolean allowMending = plugin.getConfig().getBoolean("allow-mending", false);
        if (allowMending) return;

        ItemStack item = event.getItem();
        if (item == null) return;

        if (event.getEnchantsToAdd().containsKey(Enchantment.MENDING)) {
            event.getEnchantsToAdd().remove(Enchantment.MENDING);
            if (event.getEnchanter() != null) {
                ((Player) event.getEnchanter()).sendMessage("§cMending ist deaktiviert!");
            }
        }
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        boolean allowMending = plugin.getConfig().getBoolean("allow-mending", false);
        if (allowMending) return;

        AnvilInventory inventory = event.getInventory();
        ItemStack first = inventory.getItem(0);
        ItemStack second = inventory.getItem(1);

        if (first == null || second == null) return;

        if (second.containsEnchantment(Enchantment.MENDING)) {
            event.setResult(null);
        }
    }

    @EventHandler
    public void onAnvilClick(InventoryClickEvent event) {
        boolean allowMending = plugin.getConfig().getBoolean("allow-mending", false);
        if (allowMending) return;

        if (event.getInventory().getType() != InventoryType.ANVIL) return;
        if (event.getRawSlot() != 2) return;

        ItemStack result = event.getCurrentItem();
        if (result == null) return;

        if (result.containsEnchantment(Enchantment.MENDING)) {
            event.setCancelled(true);
            if (event.getWhoClicked() instanceof Player player) {
                player.sendMessage("§cMending ist deaktiviert!");
            }
        }
    }
}
