package xyz.eze.listeners;

import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;

import xyz.eze.Main;
import xyz.eze.utils.ServerUtil;

import java.awt.*;
import java.util.UUID;

public class Player {
    public static void onPlayerConnect(PlayerConnectEvent event) {
        PlayerRef player = event.getPlayerRef();

        ServerUtil.notify(player, "Conexión establecida", "Bienvenido al servidor %player%".replace("%player%", player.getUsername()), "Fish_Jellyfish_Blue_Item");
    }
}
