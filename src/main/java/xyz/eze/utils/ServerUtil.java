package xyz.eze.utils;

import com.hypixel.hytale.protocol.ItemWithAllMetadata;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.inventory.ItemStack;
import com.hypixel.hytale.server.core.io.PacketHandler;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;

import com.hypixel.hytale.server.core.util.NotificationUtil;
import xyz.eze.Main;

import java.awt.*;
import java.util.Objects;
import java.util.UUID;

public class ServerUtil {
    public static void executeWorld(Runnable task) {
        Objects.requireNonNull(Universe.get().getDefaultWorld()).execute(task);
    }

    /*
    * 1 = Info
    * 2 = Warn
    * 3 = Error
    * @github https://github.com/Eze234/Archiplug
    */
    public static void console(String message) {
        Main.getInstance().getLogger().atSevere().log("[Archiplug] " + message);
    }

    public static void notify(PlayerRef player, String primaryMessage, String secondaryMessage, String item_id) {
        PacketHandler packerHandler = player.getPacketHandler();

        var icon = new ItemStack(item_id, 1).toPacket();

        NotificationUtil.sendNotification(
                packerHandler,
                Message.raw(primaryMessage).color(Color.GREEN),
                Message.raw(secondaryMessage).color(Color.WHITE),
                icon
        );
    }
}
