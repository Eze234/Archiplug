package xyz.eze.utils;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.Universe;

import xyz.eze.Main;

import java.awt.*;
import java.util.Objects;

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
}
