package xyz.eze;

import com.hypixel.hytale.server.core.event.events.player.PlayerConnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.Universe;
import com.hypixel.hytale.server.core.util.Config;

import xyz.eze.examples.ExampleConfig;
import xyz.eze.utils.ServerUtil;
import xyz.eze.listeners.*;
import xyz.eze.systems.*;
import xyz.eze.commands.*;

import javax.annotation.Nonnull;

public class Main extends JavaPlugin {
    private final Config<ExampleConfig> config;
    private static Main instance;

    public Main (@Nonnull JavaPluginInit init) {
        super(init);

        this.config = this.withConfig("Archiplug", ExampleConfig.CODEC);

        instance = this;
    }

    @Override
    protected void setup() {
        /* Commands */
        this.getCommandRegistry().registerCommand(new Msg());

        /* Listeners */
        this.getEventRegistry().registerGlobal(PlayerConnectEvent.class, Player::onPlayerConnect);
        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, Player::onPlayerReady);

        /* Systems */
        Universe.get().getEntityStoreRegistry().registerSystem(new PlayerDeathSystem());
    }

    @Override
    protected void start() {
        ServerUtil.console("Plugin started anashe");
    }

    @Override
    protected void shutdown() {
        instance = null;
        ServerUtil.console("Plugin turned off anashe");
    }

    public static Main getInstance() {
        return instance;
    }

    public ExampleConfig getExampleConfig() {
        return this.config.get();
    }
}
