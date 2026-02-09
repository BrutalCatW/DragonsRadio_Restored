package eu.thesociety.DragonbornSR.DragonsRadioMod.Handler;

import net.minecraftforge.event.world.WorldEvent.Unload;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import eu.thesociety.DragonbornSR.DragonsRadioMod.ModRadioBlock;

public class ClientEvent {

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void worldUnload(Unload world) {
        Cmsg.writeline("Stopping all currently running radio streams.");
        ModRadioBlock.killAllStreams();
    }
}
