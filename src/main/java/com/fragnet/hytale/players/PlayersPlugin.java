package com.fragnet.hytale.players;

import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

import javax.annotation.Nonnull;

public final class PlayersPlugin extends JavaPlugin {

    public PlayersPlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        getCommandRegistry().registerCommand(new PlayersCommand());
    }

    @Override
    protected void shutdown() {
    }
}
