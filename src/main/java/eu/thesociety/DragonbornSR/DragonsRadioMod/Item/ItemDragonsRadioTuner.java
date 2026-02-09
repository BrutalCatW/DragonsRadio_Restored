package eu.thesociety.DragonbornSR.DragonsRadioMod.Item;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.world.World;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.relauncher.Side;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockSpeaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.misc.Speaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.PacketHandler;

public class ItemDragonsRadioTuner extends Item {

    public static Speaker currentlySelected = null;

    public ItemDragonsRadioTuner() {
        this.setMaxStackSize(1);
        this.setUnlocalizedName("DragonsRadioTuner");
        this.setTextureName("DragonsRadioMod:ItemDragonsRadioTuner");
    }

    public boolean onItemUseFirst(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
            float hitX, float hitY, float hitZ) {
        Side side1 = FMLCommonHandler.instance().getEffectiveSide();
        if (!(player.worldObj.getBlock(x, y, z) instanceof BlockSpeaker)
                && !(player.worldObj.getBlock(x, y, z) instanceof BlockRadio)) {
            return false;
        } else {
            if (side1 != Side.SERVER) {
                this.hit(x, y, z, player);
            }

            return true;
        }
    }

    public void hit(int x, int y, int z, EntityPlayer player) {
        if (player.worldObj.getBlock(x, y, z) instanceof BlockSpeaker) {
            currentlySelected = new Speaker((double) x, (double) y, (double) z, player.worldObj);
            player.addChatMessage(new ChatComponentTranslation("msg.selected_speaker", new Object[0]));
        }

        if (player.worldObj.getBlock(x, y, z) instanceof BlockRadio) {
            if (currentlySelected != null) {
                TileEntityRadio ter = (TileEntityRadio) player.getEntityWorld().getTileEntity(x, y, z);
                int res = ter.canAddSpeaker(
                        player.getEntityWorld(),
                        currentlySelected.x,
                        currentlySelected.y,
                        currentlySelected.z);
                if (res == 0) {
                    Minecraft.getMinecraft().thePlayer
                            .addChatMessage(new ChatComponentTranslation("msg.added_speaker", new Object[0]));
                    PacketHandler.INSTANCE.sendToServer(
                            new MessageTERadioBlock(
                                    (double) x,
                                    (double) y,
                                    (double) z,
                                    player.worldObj,
                                    ter.streamURL,
                                    ter.isPlaying(),
                                    ter.volume,
                                    15,
                                    currentlySelected.x,
                                    currentlySelected.y,
                                    currentlySelected.z));
                } else if (res == 1) {
                    Minecraft.getMinecraft().thePlayer.addChatMessage(
                            new ChatComponentTranslation("msg.failed_adding_speaker_limit", new Object[0]));
                } else if (res == 2) {
                    Minecraft.getMinecraft().thePlayer.addChatMessage(
                            new ChatComponentTranslation("msg.failed_adding_speaker_exists", new Object[0]));
                } else {
                    Minecraft.getMinecraft().thePlayer.addChatMessage(
                            new ChatComponentTranslation("msg.failed_adding_speaker_unknown", new Object[0]));
                }
            } else {
                Minecraft.getMinecraft().thePlayer.addChatMessage(
                        new ChatComponentTranslation("msg.failed_adding_speaker_not_selected", new Object[0]));
            }
        }

    }
}
