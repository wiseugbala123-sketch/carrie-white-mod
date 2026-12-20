package com.example.carriemod.neoforge;

import com.example.carriemod.rage.RagePlatform;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

public final class NeoForgePlatform implements RagePlatform {
    @Override
    public void sendToPlayer(ServerPlayer player, CustomPacketPayload payload) {
        PacketDistributor.sendToPlayer(player, payload);
    }

    @Override
    public void sendToServer(CustomPacketPayload payload) {
        // Newer NeoForge builds move this to ClientPacketDistributor.sendToServer(payload).
        PacketDistributor.sendToServer(payload);
    }
}
