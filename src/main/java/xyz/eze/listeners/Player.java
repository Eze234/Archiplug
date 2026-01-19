package xyz.eze.listeners;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.modules.entity.damage.DeathSystems;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.flock.FlockDeathSystems.PlayerDeath;

import xyz.eze.Main;
import xyz.eze.utils.ServerUtil;

import java.awt.*;

public class Player {
    public static void onPlayerReady(PlayerReadyEvent event) {

        com.hypixel.hytale.server.core.entity.entities.Player player = event.getPlayer();

        player.sendMessage(Message.join(
                Message.raw("¡").color(Color.GREEN),
                Message.raw("%player%".replace("%player%", player.getDisplayName())).color(Color.ORANGE),
                Message.raw(" Bienvenido!").color(Color.GREEN)
        ));
    }

    public static void onPlayerConnect(PlayerConnectEvent event) {
        PlayerRef player = event.getPlayerRef();

        Universe.get().sendMessage(Message.join(
                Message.raw("%player% ".replace("%player%", player.getUsername())).color(Color.ORANGE),
                Message.raw("Bienvenido al servidorvich anasheee").color(Color.WHITE)
        ));
    }


}
