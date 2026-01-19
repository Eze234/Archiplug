package xyz.eze.commands;

import javax.annotation.Nonnull;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.arguments.system.RequiredArg;
import com.hypixel.hytale.server.core.command.system.arguments.types.ArgTypes;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.hypixel.hytale.server.core.universe.PlayerRef;

import xyz.eze.Main;
import xyz.eze.examples.ExampleConfig;

import java.awt.Color;

public class Msg extends CommandBase {
    @Nonnull
    private final RequiredArg<PlayerRef> playerArg;

    @Nonnull
    private final RequiredArg<String> messageArg;

    @Nonnull
    private static final ExampleConfig config = Main.getInstance().getExampleConfig();

    public Msg() {
        super("msg", "Send a private message to a player", false);
        this.playerArg = this.withRequiredArg("player", "xyz.ezezzz.commands.msg.arg.player",
                ArgTypes.PLAYER_REF);
        this.messageArg = this.withRequiredArg("message", "xyz.ezezzz.commands.msg.arg.message",
                ArgTypes.STRING);

        /* Aliases */
        this.addAliases("pmsg");
        this.addAliases("private");
        this.addAliases("priv");

        /* Perms */
        this.setPermissionGroup(GameMode.Adventure);
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        PlayerRef target = (PlayerRef) ctx.get(this.playerArg);

        if (ctx.sender().getUuid() == target.getUuid()) {
            ctx.sendMessage(Message.raw("No podés enviarte mensajes a vos mismo.").color(Color.RED));
            return;
        }

        String author = ctx.sender().getDisplayName();
        String message = (String) ctx.get(this.messageArg).replaceAll("\"", " ");


        target.sendMessage(Message.join(
                Message.raw("[").color(Color.YELLOW),
                Message.raw(author).color(Color.WHITE),
                Message.raw(" -> ").color(Color.RED),
                Message.raw(" Tú").color(Color.RED),
                Message.raw("] ").color(Color.YELLOW),
                Message.raw(message).color(Color.WHITE)));

        ctx.sendMessage(Message.join(
                Message.raw("[").color(Color.YELLOW),
                Message.raw(author).color(Color.WHITE),
                Message.raw(" -> ").color(Color.RED),
                Message.raw("%target%".replace("%target%", target.getUsername())).color(Color.RED),
                Message.raw("] ").color(Color.YELLOW),
                Message.raw(message).color(Color.WHITE)));
    }
}
