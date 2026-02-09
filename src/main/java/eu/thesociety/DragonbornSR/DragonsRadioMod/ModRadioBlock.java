package eu.thesociety.DragonbornSR.DragonsRadioMod;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStoppedEvent;
import cpw.mods.fml.relauncher.Side;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Data.Playlist;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Handler.ClientEvent;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Handler.ServerEvent;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.PacketHandler;
import eu.thesociety.DragonbornSR.DragonsRadioMod.player.MP3Player;

@Mod(modid = "DragonsRadioMod", name = "Dragon's Radio Mod", version = "1.7.1")
public class ModRadioBlock {

    @Instance("DragonsRadioMod")
    public static ModRadioBlock instance;
    @SidedProxy(
            clientSide = "eu.thesociety.DragonbornSR.DragonsRadioMod.ClientProxy",
            serverSide = "eu.thesociety.DragonbornSR.DragonsRadioMod.CommonProxy")
    public static CommonProxy proxy;
    public static Block blockRadio;
    public static Block blockSpeaker;
    public static Block blockDummySpeaker;
    public static Item itemDragonsRadioTuner;
    public List l;
    public int bid;
    public static int radioID;
    public static int speakerID;
    public static String defaultURL;
    public static List<MP3Player> playerList = new ArrayList();
    public Configuration config;
    public static CreativeTabs creativeTab;
    public static Playlist playlist;
    public static boolean registered = true;

    @EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        PacketHandler.init();
        Configuration config = new Configuration(
                new File(event.getModConfigurationDirectory() + "/DragonsRadioMod/DragonsRadioMod.cfg"));
        config.load();
        defaultURL = config.get("general", "defaultURL", " Please insert radio stream URL here!!!").getString();
        playlist = new Playlist(event);
        config.save();
    }

    @EventHandler
    public void init(FMLInitializationEvent evt) {
        MinecraftForge.EVENT_BUS.register(new ClientEvent());
        FMLCommonHandler.instance().bus().register(new ClientEvent());
        MinecraftForge.EVENT_BUS.register(new ServerEvent());
        FMLCommonHandler.instance().bus().register(new ServerEvent());
        ContentRegistry.registerTabs();
        ContentRegistry.registerBlocks();
        ContentRegistry.registerItems();
        Side side = FMLCommonHandler.instance().getEffectiveSide();
        if (side == Side.SERVER) {
            registered = validator.getValidity();
        }

        proxy.initTileEntities();
    }

    @EventHandler
    public void serverStop(FMLServerStoppedEvent event) {
        killAllStreams();
    }

    public static void killAllStreams() {
        Iterator var0 = playerList.iterator();

        while (var0.hasNext()) {
            MP3Player p = (MP3Player) var0.next();
            p.stop();
        }

    }
}
