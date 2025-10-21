package de.scholle.noMending;

import org.bukkit.plugin.java.JavaPlugin;

public class NoMending extends JavaPlugin {

    @Override
    public void onEnable() {
        // Config laden oder default setzen
        saveDefaultConfig();

        // Listener registrieren
        getServer().getPluginManager().registerEvents(new MendingEnchantBlocker(this), this);

        getLogger().info("NoMending Plugin aktiviert!");
    }

    @Override
    public void onDisable() {
        getLogger().info("NoMending Plugin deaktiviert!");
    }
}
