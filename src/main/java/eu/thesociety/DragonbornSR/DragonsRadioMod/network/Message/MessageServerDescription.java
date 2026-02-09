package eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import eu.thesociety.DragonbornSR.DragonsRadioMod.ModRadioBlock;
import io.netty.buffer.ByteBuf;

/** @deprecated */
@Deprecated
public class MessageServerDescription implements IMessage, IMessageHandler<MessageServerDescription, IMessage> {

    public boolean forceURL;
    public String forcedURL;

    public MessageServerDescription() {}

    public MessageServerDescription(ModRadioBlock mod) {}

    public MessageServerDescription(boolean par1forceURL, String par2forcedURL) {}

    public IMessage onMessage(MessageServerDescription message, MessageContext ctx) {
        return null;
    }

    public void fromBytes(ByteBuf buf) {}

    public void toBytes(ByteBuf buf) {}
}
