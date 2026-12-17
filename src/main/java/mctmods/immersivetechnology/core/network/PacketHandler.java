package mctmods.immersivetechnology.core.network;

import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.network.ICChannel;
import com.immersiveconvergence.api.network.MessageTileSync;

public class PacketHandler {
    public static final ICChannel CHANNEL = new ICChannel(Reference.rl("main"), "2");

    public static void initialize() {
        CHANNEL.registerMessage(OSDSyncBlock.class, OSDSyncBlock::new);
        CHANNEL.registerMessage(MessageTileSync.class, MessageTileSync::new);
    }
}
