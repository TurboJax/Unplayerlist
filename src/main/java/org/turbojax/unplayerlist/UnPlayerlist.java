package org.turbojax.unplayerlist;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class UnPlayerlist extends JavaPlugin {
    @Override
    public void onEnable() {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) { //
            new PAPIExtension().register();
        }
    }
}
