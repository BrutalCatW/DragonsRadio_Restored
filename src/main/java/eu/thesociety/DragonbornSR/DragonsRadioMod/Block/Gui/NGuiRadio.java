package eu.thesociety.DragonbornSR.DragonsRadioMod.Block.Gui;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import org.lwjgl.input.Keyboard;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Block.TileEntity.TileEntityRadio;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Gui.DRMGuiButton;
import eu.thesociety.DragonbornSR.DragonsRadioMod.Gui.DRMGuiTextField;
import eu.thesociety.DragonbornSR.DragonsRadioMod.ModRadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.Message.MessageTERadioBlock;
import eu.thesociety.DragonbornSR.DragonsRadioMod.network.PacketHandler;

public class NGuiRadio extends GuiRadio {

    private DRMGuiButton playBtn;
    private DRMGuiButton redstoneBtn;
    private DRMGuiButton volUp;
    private DRMGuiButton volDown;
    private DRMGuiButton previous;
    private DRMGuiButton next;
    private DRMGuiButton clear;
    private DRMGuiButton copy;
    private DRMGuiButton paste;
    private DRMGuiButton exit;
    private DRMGuiButton play;
    protected DRMGuiTextField streamTextBox;
    protected DRMGuiTextField volumeBox;

    public NGuiRadio(TileEntityRadio r) {
        super(r);
    }

    public void initGui() {
        Keyboard.enableRepeatEvents(true);
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        2,
                        this.width / 2 + 12,
                        this.height / 2 + 3 - 5,
                        10,
                        10,
                        58,
                        24,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        3,
                        this.width / 2 - 22,
                        this.height / 2 + 3 - 5,
                        10,
                        10,
                        48,
                        24,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        4,
                        this.width / 2 - 107,
                        this.height / 2 + 15 - 5,
                        6,
                        12,
                        75,
                        24,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        5,
                        this.width / 2 + 101,
                        this.height / 2 + 15 - 5,
                        6,
                        12,
                        81,
                        24,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        6,
                        this.width / 2 - 12 - 50,
                        this.height / 2 + 31 - 5,
                        48,
                        8,
                        48,
                        0,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        7,
                        this.width / 2 - 12 - 51,
                        this.height / 2 + 41 - 5,
                        49,
                        8,
                        96,
                        1,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        8,
                        this.width / 2 + 12 + 2,
                        this.height / 2 + 33 - 5,
                        42,
                        6,
                        145,
                        0,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        9,
                        this.width / 2 + 12 + 2,
                        this.height / 2 + 40 - 5,
                        54,
                        8,
                        187,
                        0,
                        "",
                        DRMGuiButton.guiLocation));
        this.DRMbuttonList.add(
                new DRMGuiButton(
                        10,
                        this.width / 2 + 100,
                        this.height / 2 + 3 - 5,
                        7,
                        8,
                        68,
                        24,
                        "",
                        DRMGuiButton.guiLocation));
        if (!this.redstoneButtonState) {
            this.redstoneBtn = new DRMGuiButton(
                    11,
                    this.width / 2 + 100 - 13,
                    this.height / 2 + 3 - 5,
                    8,
                    8,
                    87,
                    24,
                    "",
                    DRMGuiButton.guiLocation);
        } else {
            this.redstoneBtn = new DRMGuiButton(
                    11,
                    this.width / 2 + 100 - 13,
                    this.height / 2 + 3 - 5,
                    8,
                    8,
                    95,
                    24,
                    "",
                    DRMGuiButton.guiLocation);
        }

        if (this.radio.getWorldObj().provider.dimensionId == 0) {
            this.DRMbuttonList.add(this.redstoneBtn);
        }

        this.playBtn = new DRMGuiButton(
                1,
                this.width / 2 - 12,
                this.height / 2 + 28 - 5,
                24,
                24,
                0,
                0,
                "",
                DRMGuiButton.guiLocation);
        this.DRMbuttonList.add(this.playBtn);
        this.streamTextBox = new DRMGuiTextField(
                this.fontRendererObj,
                this.width / 2 - 100,
                this.height / 2 - 5 + 17,
                200,
                20);
        this.streamTextBox.setMaxStringLength(512);
        this.streamTextBox.setCursorPosition(1000);
        if (!this.radio.streamURL.equals("")) {
            this.streamTextBox.setText(this.radio.streamURL);
        } else {
            this.streamTextBox.setText(ModRadioBlock.defaultURL);
        }

        this.volumeBox = new DRMGuiTextField(this.fontRendererObj, this.width / 2 - 6, this.height / 2 - 5 + 4, 50, 20);
        this.volumeBox.setCursorPosition(2);
    }

    public void updateScreen() {
        super.updateScreen();
        this.streamTextBox.updateCursorCounter();
        this.volumeBox.updateCursorCounter();
        if (this.radio.isInvalid()) {
            this.mc.displayGuiScreen((GuiScreen) null);
            this.mc.setIngameFocus();
        }

        this.volumeBox.setText(" " + (int) (this.radio.volume * 10.0F));
        if (this.radio.isPlaying() && !this.playButtonPlayingState) {
            this.playButtonPlayingState = true;
            this.DRMbuttonList.remove(this.playBtn);
            this.playBtn = new DRMGuiButton(
                    1,
                    this.width / 2 - 12,
                    this.height / 2 + 28 - 5,
                    24,
                    24,
                    24,
                    0,
                    "",
                    DRMGuiButton.guiLocation);
            this.DRMbuttonList.add(this.playBtn);
        }

        if (!this.radio.isPlaying() && this.playButtonPlayingState) {
            this.playButtonPlayingState = false;
            this.DRMbuttonList.remove(this.playBtn);
            this.playBtn = new DRMGuiButton(
                    1,
                    this.width / 2 - 12,
                    this.height / 2 + 28 - 5,
                    24,
                    24,
                    0,
                    0,
                    "",
                    DRMGuiButton.guiLocation);
            this.DRMbuttonList.add(this.playBtn);
        }

        if (this.radio.listenToRedstone & !this.redstoneButtonState) {
            this.redstoneButtonState = true;
            this.DRMbuttonList.remove(this.redstoneBtn);
            this.redstoneBtn = new DRMGuiButton(
                    11,
                    this.width / 2 + 100 - 13,
                    this.height / 2 + 3 - 5,
                    8,
                    8,
                    95,
                    24,
                    "",
                    DRMGuiButton.guiLocation);
            this.DRMbuttonList.add(this.redstoneBtn);
        }

        if (!this.radio.listenToRedstone & this.redstoneButtonState) {
            this.redstoneButtonState = false;
            this.DRMbuttonList.remove(this.redstoneBtn);
            this.redstoneBtn = new DRMGuiButton(
                    11,
                    this.width / 2 + 100 - 13,
                    this.height / 2 + 3 - 5,
                    8,
                    8,
                    87,
                    24,
                    "",
                    DRMGuiButton.guiLocation);
            this.DRMbuttonList.add(this.redstoneBtn);
        }

    }

    @SideOnly(Side.CLIENT)
    public void drawScreen(int par1, int par2, float par3) {
        this.drawDefaultBackground();
        super.drawScreen(par1, par2, par3);
        this.streamTextBox.drawTextBox();
        this.volumeBox.drawTextBox();

        // Draw volume value as text
        this.fontRendererObj.drawString(
                String.valueOf((int) (this.radio.volume * 10.0F)),
                this.width / 2 - 3,
                this.height / 2 - 1,
                0xFFFFFF);
    }

    @SideOnly(Side.CLIENT)
    protected void actionPerformed(GuiButton par1GuiButton) {
        if (par1GuiButton.id == 1) {
            if (this.streamTextBox.getText().toLowerCase().endsWith(".m3u")) {
                this.radio.streamURL = this.takeFirstEntryFromM3U(this.streamTextBox.getText());
            } else if (this.streamTextBox.getText().toLowerCase().endsWith(".pls")) {
                this.radio.streamURL = this.parsePls(this.streamTextBox.getText());
            } else {
                this.radio.streamURL = this.streamTextBox.getText();
            }

            PacketHandler.INSTANCE.sendToServer(
                    new MessageTERadioBlock(
                            (double) this.radio.xCoord,
                            (double) this.radio.yCoord,
                            (double) this.radio.zCoord,
                            this.radio.getWorldObj(),
                            this.radio.streamURL,
                            !this.radio.isPlaying(),
                            this.radio.volume,
                            1));
        }

        float v;
        if (par1GuiButton.id == 2) {
            this.saving = false;
            v = (float) ((double) this.radio.volume + 0.1D);
            if (v > 0.0F && v <= 1.0F) {
                PacketHandler.INSTANCE.sendToServer(
                        new MessageTERadioBlock(
                                (double) this.radio.xCoord,
                                (double) this.radio.yCoord,
                                (double) this.radio.zCoord,
                                this.radio.getWorldObj(),
                                this.radio.streamURL,
                                this.radio.isPlaying(),
                                v,
                                2));
            }
        }

        if (par1GuiButton.id == 3) {
            this.saving = false;
            v = (float) ((double) this.radio.volume - 0.1D);
            if (v > 0.0F && v <= 1.0F) {
                PacketHandler.INSTANCE.sendToServer(
                        new MessageTERadioBlock(
                                (double) this.radio.xCoord,
                                (double) this.radio.yCoord,
                                (double) this.radio.zCoord,
                                this.radio.getWorldObj(),
                                this.radio.streamURL,
                                this.radio.isPlaying(),
                                v,
                                3));
            }
        }

        if (par1GuiButton.id == 4) {
            this.saving = false;
            if (ModRadioBlock.playlist.playlist.size() != 0) {
                if (0 < ModRadioBlock.playlist.currentStream) {
                    --ModRadioBlock.playlist.currentStream;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                } else {
                    ModRadioBlock.playlist.currentStream = ModRadioBlock.playlist.playlist.size() - 1;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                }

                this.streamTextBox.setCursorPositionZero();
                this.streamTextBox.setText(this.URL);
            }
        }

        if (par1GuiButton.id == 5) {
            this.saving = false;
            if (ModRadioBlock.playlist.playlist.size() != 0) {
                if (ModRadioBlock.playlist.playlist.size() - 1 > ModRadioBlock.playlist.currentStream) {
                    ++ModRadioBlock.playlist.currentStream;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                } else {
                    ModRadioBlock.playlist.currentStream = 0;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                }

                this.streamTextBox.setCursorPositionZero();
                this.streamTextBox.setText(this.URL);
            }
        }

        if (par1GuiButton.id == 6) {
            this.saving = false;
            this.streamTextBox.setText("");
            this.streamTextBox.setCursorPositionZero();
        }

        if (par1GuiButton.id == 7) {
            Toolkit toolkit = Toolkit.getDefaultToolkit();
            Clipboard clipboard = toolkit.getSystemClipboard();

            try {
                String result = (String) clipboard.getData(DataFlavor.stringFlavor);
                this.streamTextBox.setText(result);
            } catch (Exception var5) {}
        }

        if (par1GuiButton.id == 8 && !ModRadioBlock.playlist.playlist.contains(this.streamTextBox.getText())) {
            ModRadioBlock.playlist.add(this.streamTextBox.getText());
        }

        if (par1GuiButton.id == 9) {
            ModRadioBlock.playlist.remove(this.streamTextBox.getText());
            if (ModRadioBlock.playlist.playlist.size() != 0) {
                if (0 < ModRadioBlock.playlist.currentStream) {
                    --ModRadioBlock.playlist.currentStream;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                } else {
                    ModRadioBlock.playlist.currentStream = ModRadioBlock.playlist.playlist.size() - 1;
                    this.URL = (String) ModRadioBlock.playlist.playlist.get(ModRadioBlock.playlist.currentStream);
                }

                this.streamTextBox.setText(this.URL);
            } else {
                this.streamTextBox.setText(ModRadioBlock.defaultURL);
            }
        }

        if (par1GuiButton.id == 10) {
            Minecraft.getMinecraft().displayGuiScreen((GuiScreen) null);
            Minecraft.getMinecraft().setIngameFocus();
        }

        if (par1GuiButton.id == 11) {
            if (!this.redstoneButtonState) {
                PacketHandler.INSTANCE.sendToServer(
                        new MessageTERadioBlock(
                                (double) this.radio.xCoord,
                                (double) this.radio.yCoord,
                                (double) this.radio.zCoord,
                                this.radio.getWorldObj(),
                                this.radio.streamURL,
                                this.radio.isPlaying(),
                                this.radio.volume,
                                11));
            } else {
                PacketHandler.INSTANCE.sendToServer(
                        new MessageTERadioBlock(
                                (double) this.radio.xCoord,
                                (double) this.radio.yCoord,
                                (double) this.radio.zCoord,
                                this.radio.getWorldObj(),
                                this.radio.streamURL,
                                this.radio.isPlaying(),
                                this.radio.volume,
                                12));
            }
        }

    }

    protected void mouseClicked(int par1, int par2, int par3) {
        super.mouseClicked(par1, par2, par3);
        this.streamTextBox.mouseClicked(par1, par2, par3);
    }

    protected void keyTyped(char par1, int par2) {
        this.streamTextBox.textboxKeyTyped(par1, par2);
        if (par1 == '\r') {
            this.actionPerformed((GuiButton) this.DRMbuttonList.get(1));
        }

        super.keyTyped(par1, par2);
    }
}
