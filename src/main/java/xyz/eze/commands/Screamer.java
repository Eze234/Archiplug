package xyz.eze.commands;

import javax.annotation.Nonnull;

import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.protocol.packets.interface_.CustomPageLifetime;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.asset.type.soundevent.config.SoundEvent;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.CommandSender;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.SoundUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import xyz.eze.gui.FoxyIndexGui;

import java.awt.Color;

public class Screamer extends CommandBase {

    @Nonnull
    private final RequiredArg<PlayerRef> playerArg;

    public Screamer() {
        super("foxy", "Send a screamer to a player", false);
        this.playerArg = this.withRequiredArg("player", "xyz.ezezzz.commands.msg.arg.player", ArgTypes.PLAYER_REF);

        this.addAliases("scream");
        this.addAliases("rs");
        this.addAliases("foxi");
        this.addAliases("agus");

        this.setPermissionGroup(GameMode.Adventure);
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        if (!ctx.sender().getDisplayName().equals("EzeWithZ") && !ctx.sender().getDisplayName().equals("BadEndingg")) {
            ctx.sendMessage(Message.join(
                    Message.raw("[Archiplug] ").color(Color.RED),
                    Message.raw("No tienes permiso para utilizar este comando.").color(Color.WHITE)
            ));
            return;
        }

        CommandSender sender = ctx.sender();
        PlayerRef targetRef = this.playerArg.get(ctx);

        if (targetRef == null) return;

        Ref<EntityStore> entityRef = targetRef.getReference();
        if (entityRef == null || !entityRef.isValid()) return;

        Store<EntityStore> store = entityRef.getStore();
        World world = store.getExternalData().getWorld();

        world.execute(() -> {
            Player playerComponent = store.getComponent(entityRef, Player.getComponentType());
            if (playerComponent == null) return;

            if (sender != playerComponent) {
                sender.sendMessage(Message.raw("Enviado screamer a " + targetRef.getUsername()).color(Color.GREEN));
            }

            int soundEventIndex = SoundEvent.getAssetMap().getIndex("SFX_FoxyScream");
            if (soundEventIndex != -1) {
                SoundUtil.playSoundEvent2dToPlayer(targetRef, soundEventIndex, com.hypixel.hytale.protocol.SoundCategory.UI, 1.0F, 1.0F);
            }

            playerComponent.getPageManager().openCustomPage(entityRef, store, new FoxyIndexGui(targetRef, CustomPageLifetime.CantClose));
        });
    }
}
