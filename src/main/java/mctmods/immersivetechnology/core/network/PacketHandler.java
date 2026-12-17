package mctmods.immersivetechnology.core.network;

import mctmods.immersivetechnology.core.util.Reference;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@SuppressWarnings("unused") @EventBusSubscriber(modid = Reference.MODID) public class PacketHandler {

    private static final String PROTOCOL_VERSION = "1";

    @SubscribeEvent public static void register(final RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);
        registrar.playToClient(
                OSDSyncBlock.TYPE,
                OSDSyncBlock.STREAM_CODEC,
                OSDSyncBlock::handle
        );
    }

    public static void sendToDimension(ServerLevel level, CustomPacketPayload message) {
        if (level != null && message != null) { PacketDistributor.sendToPlayersInDimension(level, message); }
    }

    public static void sendToAll(CustomPacketPayload message) {
        if (message != null) { PacketDistributor.sendToAllPlayers(message); }
    }
}
