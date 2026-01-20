package com.fragnet.hytale.players;

import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.universe.Universe;

import java.util.concurrent.CompletableFuture;

public class PlayersCommand extends AbstractCommand {

    public PlayersCommand() {
        super("players", "Shows online players with their UUIDs");
    }

    @Override
    protected CompletableFuture<Void> execute(CommandContext context) {
        var worlds = Universe.get().getWorlds();
        int totalPlayers = Universe.get().getPlayerCount();

        if (totalPlayers == 0) {
            context.sender().sendMessage(Message.raw("No players online."));
            return CompletableFuture.completedFuture(null);
        }

        context.sender().sendMessage(Message.raw("Online players (" + totalPlayers + "):"));

        for (var entry : worlds.entrySet()) {
            var world = entry.getValue();
            for (var player : world.getPlayerRefs()) {
                String line = "- " + player.getUsername() + " [" + player.getUuid() + "] (World: " + world.getName() + ")";
                context.sender().sendMessage(Message.raw(line));
            }
        }

        return CompletableFuture.completedFuture(null);
    }
}
