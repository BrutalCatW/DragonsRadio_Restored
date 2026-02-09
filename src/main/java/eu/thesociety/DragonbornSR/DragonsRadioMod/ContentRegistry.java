package eu.thesociety.DragonbornSR.DragonsRadioMod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockDummySpeaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.BlockSpeaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntitySpeaker;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Item.ItemDragonsRadioTuner;

public class ContentRegistry {

    ContentRegistry() {}

    public static void registerBlocks() {
        ModRadioBlock.blockRadio = new BlockRadio();
        GameRegistry.registerBlock(ModRadioBlock.blockRadio, "Radio");
        GameRegistry.registerTileEntity(TileEntityRadio.class, "Radio");
        GameRegistry.addRecipe(
                new ItemStack(ModRadioBlock.blockRadio),
                new Object[] { "  y", "xyx", "xzx", 'x', new ItemStack(Blocks.stone), 'y',
                        new ItemStack(Items.redstone), 'z', new ItemStack(Items.iron_ingot) });
        ModRadioBlock.blockRadio.setCreativeTab(ModRadioBlock.creativeTab);
        ModRadioBlock.blockSpeaker = new BlockSpeaker();
        GameRegistry.registerBlock(ModRadioBlock.blockSpeaker, "Speaker");
        GameRegistry.registerTileEntity(TileEntitySpeaker.class, "Speaker");
        GameRegistry.addRecipe(
                new ItemStack(ModRadioBlock.blockSpeaker),
                new Object[] { "xxx", "xyx", "xzx", 'x', new ItemStack(Blocks.stone), 'y',
                        new ItemStack(Items.redstone), 'z', new ItemStack(Items.record_13) });
        ModRadioBlock.blockSpeaker.setCreativeTab(ModRadioBlock.creativeTab);
        ModRadioBlock.blockDummySpeaker = new BlockDummySpeaker();
        GameRegistry.registerBlock(ModRadioBlock.blockDummySpeaker, "DummySpeaker");
        GameRegistry.addRecipe(
                new ItemStack(ModRadioBlock.blockDummySpeaker),
                new Object[] { "xxx", "xyx", "xxx", 'x', new ItemStack(Blocks.stone), 'y',
                        new ItemStack(Items.redstone) });
        ModRadioBlock.blockDummySpeaker.setCreativeTab(ModRadioBlock.creativeTab);
        ModRadioBlock.itemDragonsRadioTuner = new ItemDragonsRadioTuner();
        GameRegistry.registerItem(ModRadioBlock.itemDragonsRadioTuner, "DragonsRadioTuner");
        GameRegistry.addRecipe(
                new ItemStack(ModRadioBlock.itemDragonsRadioTuner),
                new Object[] { "  x", "  y", "  z", 'x', new ItemStack(Items.record_13), 'y',
                        new ItemStack(Items.record_13), 'z', new ItemStack(Items.stick) });
        ModRadioBlock.itemDragonsRadioTuner.setCreativeTab(ModRadioBlock.creativeTab);
    }

    public static void registerItems() {}

    public static void registerTabs() {
        ModRadioBlock.creativeTab = new CreativeTabs("tabRadioMod") {

            @SideOnly(Side.CLIENT)
            public Item getTabIconItem() {
                return Item.getItemFromBlock(ModRadioBlock.blockRadio);
            }

            @SideOnly(Side.CLIENT)
            public String getTranslatedTabLabel() {
                return StatCollector.translateToLocal("itemGroup.tabRadioMod");
            }
        };
    }

    public static boolean checkBlock(World w, int x, int y, int z) {
        return w.getBlock(x, y, z) instanceof BlockRadio;
    }
}
