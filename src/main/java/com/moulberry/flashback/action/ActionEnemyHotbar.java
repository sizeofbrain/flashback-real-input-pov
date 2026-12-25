package com.moulberry.flashback.action;

import com.moulberry.flashback.Flashback;
import com.moulberry.flashback.playback.ReplayServer;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.Identifier;

public class ActionEnemyHotbar implements Action {

    private static final Identifier NAME = Flashback.createIdentifier("action/enemy_hotbar_optional");
    public static final ActionEnemyHotbar INSTANCE = new ActionEnemyHotbar();

    private ActionEnemyHotbar() {
    }

    @Override
    public Identifier name() {
        return NAME;
    }

    @Override
    public void handle(ReplayServer replayServer, RegistryFriendlyByteBuf friendlyByteBuf) {
        replayServer.handleEnemyHotbar(friendlyByteBuf);
    }

}
