package eu.thesociety.DragonbornSR.DragonsRadioMod.Block;

import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntitySpeaker;

public class BlockSpeaker extends Block implements ITileEntityProvider {

    @SideOnly(Side.CLIENT)
    public static IIcon topIcon;
    @SideOnly(Side.CLIENT)
    public static IIcon bottomIcon;
    @SideOnly(Side.CLIENT)
    public static IIcon sideIcon;
    @SideOnly(Side.CLIENT)
    public static IIcon rearIcon;
    @SideOnly(Side.CLIENT)
    public static IIcon backIcon;

    public BlockSpeaker() {
        super(Material.iron);
        this.setHardness(2.0F);
        this.setResistance(10.0F);
        this.setBlockName("Speaker");
        this.setStepSound(Block.soundTypeMetal);
    }

    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(IIconRegister ir) {
        sideIcon = ir.registerIcon("dragonsradiomod:speaker_side");
        rearIcon = ir.registerIcon("dragonsradiomod:speaker_rear");
    }

    @SideOnly(Side.CLIENT)
    public IIcon getIcon(int i, int j) {
        switch (i) {
            case 2:
                if (j == 1) {
                    return rearIcon;
                }

                return sideIcon;
            case 3:
                if (j == 0) {
                    return rearIcon;
                } else {
                    if (j == 3) {
                        return rearIcon;
                    }

                    return sideIcon;
                }
            case 4:
                if (j == 4) {
                    return rearIcon;
                }

                return sideIcon;
            case 5:
                if (j == 2) {
                    return rearIcon;
                }

                return sideIcon;
            default:
                return sideIcon;
        }
    }

    public void onBlockClicked(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLiving,
            ItemStack par6ItemStack) {}

    public void onBlockPlacedBy(World par1World, int par2, int par3, int par4, EntityLivingBase par5EntityLiving,
            ItemStack par6ItemStack) {
        int l = MathHelper.floor_double((double) (par5EntityLiving.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        par1World.setBlockMetadataWithNotify(par2, par3, par4, l + 1, 2);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int metadata) {
        return new TileEntitySpeaker();
    }
}
