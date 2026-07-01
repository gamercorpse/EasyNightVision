package com.gamercorpse.easynightvision.commands;

import com.gamercorpse.easynightvision.EasyNightVision;
import com.gamercorpse.easynightvision.utils.ColorUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Collections;
import java.util.List;

public class NightVisionCommand implements CommandExecutor, TabCompleter {

    private final EasyNightVision plugin;

    public NightVisionCommand(EasyNightVision plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (!(sender instanceof Player player)) {
            sender.sendMessage(ColorUtil.color("&cOnly players can use this command."));
            return true;
        }

        if (!player.hasPermission("easynightvision.use")) {
            player.sendMessage(ColorUtil.color("&cYou do not have permission to use this command."));
            return true;
        }

        if (player.hasPotionEffect(PotionEffectType.NIGHT_VISION)) {
            player.removePotionEffect(PotionEffectType.NIGHT_VISION);
            player.sendMessage(ColorUtil.color("&cNight vision disabled."));
        } else {
            player.addPotionEffect(new PotionEffect(
                    PotionEffectType.NIGHT_VISION,
                    Integer.MAX_VALUE,
                    0,
                    false,
                    false,
                    true
            ));

            player.sendMessage(ColorUtil.color("&aNight vision enabled."));
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return Collections.emptyList();
    }
}