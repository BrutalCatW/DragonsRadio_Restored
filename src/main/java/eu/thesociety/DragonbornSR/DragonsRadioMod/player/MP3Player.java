package eu.thesociety.DragonbornSR.DragonsRadioMod.player;

import java.net.URL;

import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

import cpw.mods.fml.client.FMLClientHandler;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.PacketHandler;

public class MP3Player extends DPlaybackListener implements Runnable {

    private String streamURL;
    private DAdvancedPlayer player;
    private Thread pThread;
    private TileEntityRadio entity;
    private int x;
    private int y;
    private int z;
    private World world;

    public MP3Player(String mp3url, World w, int a, int b, int c) {
        try {
            this.world = w;
            this.x = a;
            this.y = b;
            this.z = c;
            this.streamURL = mp3url;
            this.pThread = new Thread(this);
            this.pThread.start();
        } catch (Exception var7) {
            var7.printStackTrace();
        }

    }

    public void run() {
        try {
            this.player = new DAdvancedPlayer((new URL(this.streamURL)).openConnection().getInputStream());
            this.player.setID(this.world, this.x, this.y, this.z);
            this.player.setPlayBackListener(this);
            this.player.play();
        } catch (Exception var2) {
            PacketHandler.INSTANCE.sendToServer(
                    new MessageTERadioBlock(
                            (double) this.x,
                            (double) this.y,
                            (double) this.z,
                            this.world,
                            this.streamURL,
                            !this.isPlaying(),
                            0.1F,
                            1));
            FMLClientHandler.instance().getClient().thePlayer
                    .addChatMessage(new ChatComponentTranslation("msg.invalid_link", new Object[0]));
        }

    }

    public void stop() {
        if (this.player != null && this.isPlaying()) {
            this.player.stop();
        }

    }

    public void playbackStarted(DPlayBackEvent evt) {}

    public void playbackFinished(DPlayBackEvent evt) {}

    public boolean isPlaying() {
        return this.pThread.isAlive();
    }

    public void setVolume(float f) {
        if (this.player != null) {
            this.player.setVolume(f);
        }

    }

    public float getVolume() {
        return this.player.getVolume();
    }
}
