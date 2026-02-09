package eu.thesociety.DragonbornSR.DragonsRadioMod.network;

import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;

public class PacketHandler {

    public static final SimpleNetworkWrapper INSTANCE;

    public static void init() {
        INSTANCE.registerMessage(RadioBlockMessageHandlerServer.class, MessageTERadioBlock.class, 0, Side.SERVER);
        INSTANCE.registerMessage(RadioBlockMessageHandlerClient.class, MessageTERadioBlock.class, 0, Side.CLIENT);
    }

    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("DragonsRadioMod");
    }
}
