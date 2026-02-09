package eu.thesociety.DragonbornSR.DragonsRadioMod.network;

import cpw.mods.fml.client.FMLClientHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import cpw.mods.fml.relauncher.Side;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;

public class RadioBlockMessageHandlerClient implements IMessageHandler<MessageTERadioBlock, IMessage> {

    public IMessage onMessage(MessageTERadioBlock message, MessageContext ctx) {
        Side side = FMLCommonHandler.instance().getEffectiveSide();
        if (side == Side.SERVER) {
            return null;
        } else {
            TileEntityRadio tileEntity = null;
            int var10001 = (int) message.x;
            int var10002 = (int) message.y;
            tileEntity = (TileEntityRadio) FMLClientHandler.instance().getClient().theWorld
                    .getTileEntity(var10001, var10002, (int) message.z);
            if (tileEntity == null) {
                return null;
            } else {
                if (tileEntity instanceof TileEntityRadio) {
                    if (message.mode == 15) {
                        tileEntity.addSpeaker(tileEntity.getWorldObj(), message.tx, message.ty, message.tz);
                        return null;
                    }

                    if (message.mode == 11 || message.mode == 14) {
                        tileEntity.listenToRedstone = true;
                    }

                    if (message.mode == 12 || message.mode == 13) {
                        tileEntity.listenToRedstone = false;
                    }

                    if (message.volume > 0.0F && message.volume <= 1.0F) {
                        tileEntity.volume = message.volume;
                    }

                    tileEntity.streamURL = message.streamURL;
                    if (message.mode == 1 || message.mode == 13 || message.mode == 14) {
                        if (message.isPlaying) {
                            tileEntity.startStream();
                        } else {
                            tileEntity.stopStream();
                        }
                    }
                }

                return null;
            }
        }
    }
}
