package com.gamercorpse.easynightvision;

import com.gamercorpse.easynightvision.commands.NightVisionCommand;
import com.gamercorpse.easynightvision.listeners.PlayerQuitListener;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class EasyNightVision extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        PluginCommand nvCommand = getCommand("nv");
        if (nvCommand != null) {
            NightVisionCommand command = new NightVisionCommand(this);
            nvCommand.setExecutor(command);
            nvCommand.setTabCompleter(command);
        } else {
            getLogger().severe("Command /nv is missing from plugin.yml!");
        }

        getServer().getPluginManager().registerEvents(new PlayerQuitListener(), this);

        getLogger().info("EasyNightVision has been enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("EasyNightVision has been disabled.");
    }
}