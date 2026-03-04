package eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity;

import java.util.ArrayList;
import java.util.Iterator;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockSpeaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.ModRadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.misc.Speaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.PacketHandler;
import eu.thesociety.DragonbornSR.DragonsRadioMod.player.MP3Player;

public class TileEntityRadio extends TileEntity {

    private MP3Player player = null;
    public boolean isPlaying = false;
    public String streamURL = "";
    public boolean blockExists = true;
    private World world;
    public float volume = 0.1F;
    private boolean redstoneInput = false;
    public boolean listenToRedstone = false;
    private boolean scheduledRedstoneInput = false;
    private boolean scheduleRedstoneInput = false;
    public ArrayList<Speaker> speakers = new ArrayList();
    private int th = 0;
    double cx = 0.0D;
    double cy = 0.0D;
    double cz = 0.0D;
    private int speakersCount = 0;

    public TileEntityRadio(World w) {
        this.world = w;
        if (this.isPlaying) {
            this.startStream();
        }

    }

    public TileEntityRadio() {
        if (this.isPlaying) {
            this.startStream();
        }

    }

    public void deleted() {
        this.blockExists = false;
    }

    public void setWorld(World w) {
        this.world = w;
    }

    public void startStream() {
        Side side = FMLCommonHandler.instance().getEffectiveSide();
        if (!ModRadioBlock.playerList.contains(this.player)) {
            this.isPlaying = true;
            if (side == Side.CLIENT) {
                this.player = new MP3Player(this.streamURL, this.world, this.xCoord, this.yCoord, this.zCoord);
                ModRadioBlock.playerList.add(this.player);
            }
        }

    }

    public void stopStream() {
        Side side = FMLCommonHandler.instance().getEffectiveSide();
        if (ModRadioBlock.playerList.contains(this.player)) {
            if (side == Side.CLIENT) {
                this.player.stop();
            }

            ModRadioBlock.playerList.remove(this.player);
            this.isPlaying = false;
        }

    }

    public boolean isPlaying() {
        return this.isPlaying;
    }

    @SideOnly(Side.CLIENT)
    public void validate() {
        this.stopStream();
        super.validate();
    }

    public void updateEntity() {
        Side side = FMLCommonHandler.instance().getEffectiveSide();
        Iterator var2;
        Speaker s;
        if (side == Side.CLIENT) {
            ++this.th;
            if (this.th >= 10) {
                this.th = 0;
                var2 = this.speakers.iterator();

                while (var2.hasNext()) {
                    s = (Speaker) var2.next();
                    Block sb = this.getWorldObj().getBlock((int) s.x, (int) s.y, (int) s.z);
                    if (!(sb instanceof BlockSpeaker)) {
                        if (this.getWorldObj().getChunkFromChunkCoords((int) s.x, (int) s.z).isChunkLoaded) {
                            this.speakers.remove(s);
                        }
                        break;
                    }
                }
            }

            if (Minecraft.getMinecraft().thePlayer != null && this.player != null && !this.isInvalid()) {
                float vol = this.getClosest();
                if (vol > 10000.0F * this.volume) {
                    this.player.setVolume(0.0F);
                } else {
                    float v2 = 10000.0F / vol / 100.0F;
                    if (v2 > 1.0F) {
                        this.player.setVolume(1.0F * this.volume * this.volume);
                    } else {
                        this.player.setVolume(v2 * this.volume * this.volume);
                    }
                }

                if (vol == 0.0F) {
                    this.validate();
                }
            }
        } else {
            if (this.isPlaying()) {
                ++this.th;
                if (this.th >= 60) {
                    this.th = 0;
                    var2 = this.speakers.iterator();

                    while (var2.hasNext()) {
                        s = (Speaker) var2.next();
                        if (!(this.worldObj.getBlock((int) s.x, (int) s.y, (int) s.z) instanceof BlockSpeaker)) {
                            if (this.worldObj.getChunkFromChunkCoords((int) s.x, (int) s.z).isChunkLoaded) {
                                this.speakers.remove(s);
                            }
                            break;
                        }
                    }
                }
            }

            if (this.scheduleRedstoneInput && this.listenToRedstone) {
                if (!this.scheduledRedstoneInput && this.redstoneInput) {
                    this.isPlaying = !this.isPlaying;
                    PacketHandler.INSTANCE.sendToAll(
                            new MessageTERadioBlock(
                                    (double) this.xCoord,
                                    (double) this.yCoord,
                                    (double) this.zCoord,
                                    this.getWorldObj(),
                                    this.streamURL,
                                    this.isPlaying,
                                    this.volume,
                                    1));
                }

                this.redstoneInput = this.scheduledRedstoneInput;
                this.scheduleRedstoneInput = false;
                this.scheduledRedstoneInput = false;
            }
        }

    }

    public void readFromNBT(NBTTagCompound par1NBTTagCompound) {
        super.readFromNBT(par1NBTTagCompound);
        this.streamURL = par1NBTTagCompound.getString("streamurl");
        this.volume = par1NBTTagCompound.getFloat("volume");
        this.listenToRedstone = par1NBTTagCompound.getBoolean("input");
        this.redstoneInput = par1NBTTagCompound.getBoolean("lastInput");
        this.isPlaying = par1NBTTagCompound.getBoolean("lastState");
        this.speakersCount = par1NBTTagCompound.getInteger("speakersCount");

        for (int i = 0; i < this.speakersCount; ++i) {
            double x = par1NBTTagCompound.getDouble("speakerX" + i);
            double y = par1NBTTagCompound.getDouble("speakerY" + i);
            double z = par1NBTTagCompound.getDouble("speakerZ" + i);
            this.addSpeaker(this.getWorldObj(), x, y, z);
        }

    }

    public void writeToNBT(NBTTagCompound par1NBTTagCompound) {
        super.writeToNBT(par1NBTTagCompound);
        par1NBTTagCompound.setString("streamurl", this.streamURL);
        par1NBTTagCompound.setFloat("volume", this.volume);
        par1NBTTagCompound.setBoolean("input", this.listenToRedstone);
        par1NBTTagCompound.setBoolean("lastInput", this.redstoneInput);
        par1NBTTagCompound.setBoolean("lastState", this.isPlaying);
        par1NBTTagCompound.setInteger("speakersCount", this.speakers.size());

        for (int i = 0; i < this.speakers.size(); ++i) {
            par1NBTTagCompound.setDouble("speakerX" + i, ((Speaker) this.speakers.get(i)).x);
            par1NBTTagCompound.setDouble("speakerY" + i, ((Speaker) this.speakers.get(i)).y);
            par1NBTTagCompound.setDouble("speakerZ" + i, ((Speaker) this.speakers.get(i)).z);
        }

    }

    public Packet getDescriptionPacket() {
        Iterator var1 = this.speakers.iterator();

        while (var1.hasNext()) {
            Speaker s = (Speaker) var1.next();
            PacketHandler.INSTANCE.sendToDimension(
                    new MessageTERadioBlock(
                            (double) this.xCoord,
                            (double) this.yCoord,
                            (double) this.zCoord,
                            this.worldObj,
                            "",
                            false,
                            1.0F,
                            15,
                            s.x,
                            s.y,
                            s.z),
                    this.getWorldObj().provider.dimensionId);
        }

        int mode = 1;
        if (this.listenToRedstone) {
            mode = 1;
        }

        return PacketHandler.INSTANCE.getPacketFrom(new MessageTERadioBlock(this));
    }

    public boolean getListenRedstoneInput() {
        return this.listenToRedstone;
    }

    public void setRedstoneInput(boolean input) {
        if (input) {
            this.scheduledRedstoneInput = input;
        }

        this.scheduleRedstoneInput = true;
    }

    private boolean checkIfSpeakerExists(World w, int x, int y, int z) {
        return w.getBlock(x, y, z) instanceof BlockSpeaker;
    }

    public int addSpeaker(World w, double x, double y, double z) {
        if (this.speakers.size() >= 30) {
            return 1;
        } else {
            Iterator var8 = this.speakers.iterator();

            Speaker s;
            do {
                if (!var8.hasNext()) {
                    this.speakers.add(new Speaker(x, y, z, w));
                    return 0;
                }

                s = (Speaker) var8.next();
            } while (s.x != x || s.y != y || s.z != z);

            return 2;
        }
    }

    public int canAddSpeaker(World w, double x, double y, double z) {
        if (this.speakers.size() >= 30) {
            return 1;
        } else {
            Iterator var8 = this.speakers.iterator();

            Speaker s;
            do {
                if (!var8.hasNext()) {
                    return 0;
                }

                s = (Speaker) var8.next();
            } while (s.x != x || s.y != y || s.z != z);

            return 2;
        }
    }

    private float getClosest() {
        float closest = (float) this.getDistanceFrom(
                Minecraft.getMinecraft().thePlayer.posX,
                Minecraft.getMinecraft().thePlayer.posY,
                Minecraft.getMinecraft().thePlayer.posZ);
        if (!this.speakers.isEmpty()) {
            Iterator var2 = this.speakers.iterator();

            while (var2.hasNext()) {
                Speaker s = (Speaker) var2.next();
                float distance = (float) Math.pow(Minecraft.getMinecraft().thePlayer.getDistance(s.x, s.y, s.z), 2.0D);
                if (closest > distance) {
                    closest = distance;
                }
            }
        }

        return closest;
    }
}
