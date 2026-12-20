package com.example.carriemod.neoforge;

import com.example.carriemod.CarrieMod;
import com.example.carriemod.client.CarrieClient;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.NeoForge;

/** Loaded only on the client, in addition to CarrieModNeoForge. */
@Mod(value = CarrieMod.MOD_ID, dist = Dist.CLIENT)
public final class CarrieModNeoForgeClient {
    public CarrieModNeoForgeClient(IEventBus modBus, ModContainer container) {
        modBus.addListener((RegisterKeyMappingsEvent e) -> {
            e.register(CarrieClient.RAGE_KEY);
            e.register(CarrieClient.WHEEL_KEY);
        });
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> CarrieClient.onClientTick(Minecraft.getInstance()));
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut e) -> CarrieClient.onDisconnect());
    }
}
