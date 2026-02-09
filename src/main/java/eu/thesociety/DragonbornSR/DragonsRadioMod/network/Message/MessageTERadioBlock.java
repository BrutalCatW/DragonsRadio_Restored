package eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message;

import net.minecraft.world.World;

import cpw.mods.fml.common.network.simpleimpl.IMessage;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import io.netty.buffer.ByteBuf;

public class MessageTERadioBlock implements IMessage {

    public double x;
    public double y;
    public double z;
    public int mode;
    public int dim;
    public double tx = 0.0D;
    public double ty = 0.0D;
    public double tz = 0.0D;
    public String streamURL;
    public boolean isPlaying;
    public float volume;
    public World world;

    public MessageTERadioBlock() {}

    public MessageTERadioBlock(TileEntityRadio radio) {
        this.x = (double) radio.xCoord;
        this.y = (double) radio.yCoord;
        this.z = (double) radio.zCoord;
        this.world = radio.getWorldObj();
        this.dim = this.world.provider.dimensionId;
        this.streamURL = radio.streamURL;
        this.isPlaying = radio.isPlaying;
        this.volume = radio.volume;
        int mode = 13;
        if (radio.listenToRedstone) {
            mode = 14;
        }

        this.mode = mode;
    }

    public MessageTERadioBlock(double x, double y, double z, World world, String streamURL, boolean isPlaying,
            float volume, int mode) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
        this.dim = world.provider.dimensionId;
        this.streamURL = streamURL;
        this.isPlaying = isPlaying;
        this.volume = volume;
        this.mode = mode;
    }

    public MessageTERadioBlock(double x, double y, double z, World world, String streamURL, boolean isPlaying,
            float volume, int mode, double tx, double ty, double tz) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.world = world;
        this.dim = world.provider.dimensionId;
        this.streamURL = streamURL;
        this.isPlaying = isPlaying;
        this.volume = volume;
        this.mode = mode;
        this.tx = tx;
        this.ty = ty;
        this.tz = tz;
    }

    public void fromBytes(ByteBuf buf) {
        this.mode = buf.readInt();
        this.x = buf.readDouble();
        this.y = buf.readDouble();
        this.z = buf.readDouble();
        this.dim = buf.readInt();
        int streamURLlenght = buf.readInt();
        this.streamURL = new String(buf.readBytes(streamURLlenght).array());
        this.isPlaying = buf.readBoolean();
        this.volume = buf.readFloat();
        this.tx = buf.readDouble();
        this.ty = buf.readDouble();
        this.tz = buf.readDouble();
    }

    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.mode);
        buf.writeDouble(this.x);
        buf.writeDouble(this.y);
        buf.writeDouble(this.z);
        buf.writeInt(this.dim);
        buf.writeInt(this.streamURL.length());
        buf.writeBytes(this.streamURL.getBytes());
        buf.writeBoolean(this.isPlaying);
        buf.writeFloat(this.volume);
        buf.writeDouble(this.tx);
        buf.writeDouble(this.ty);
        buf.writeDouble(this.tz);
    }
}
