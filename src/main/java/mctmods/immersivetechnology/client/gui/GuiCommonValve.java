package mctmods.immersivetechnology.client.gui;

import mctmods.immersivetechnology.common.tileentities.valve.TileEntityCommonValve;

import com.immersiveconvergence.ImmersiveConvergence;
import com.immersiveconvergence.api.client.gui.ICNumericTextFields;
import com.immersiveconvergence.api.network.TileSyncMessage;
import java.io.IOException;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.nbt.NBTTagCompound;
import org.lwjgl.input.Keyboard;

public abstract class GuiCommonValve extends GuiScreen {
	GuiTextField limitPacket;
	GuiTextField limitTime;
	GuiTextField destinationKeep;
	TileEntityCommonValve tile;

	@Override public void onGuiClosed() {
		NBTTagCompound tag = new NBTTagCompound();
		tag.setInteger("packetLimit", !limitPacket.getText().isEmpty() ? ICNumericTextFields.parseInt(limitPacket.getText()) : -1);
		tag.setInteger("timeLimit", !limitTime.getText().isEmpty() ? ICNumericTextFields.parseInt(limitTime.getText()) : -1);
		tag.setInteger("keepSize", !destinationKeep.getText().isEmpty() ? ICNumericTextFields.parseInt(destinationKeep.getText()) : -1);
		ImmersiveConvergence.packetHandler.sendToServer(new TileSyncMessage(tile, tag));
	}

	@Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
		super.mouseClicked(mouseX, mouseY, mouseButton);
		ICNumericTextFields.mouseClicked(mouseX, mouseY, mouseButton, limitPacket, limitTime, destinationKeep);
	}

	@Override public boolean doesGuiPauseGame() { return false; }

	@Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
		if (keyCode == Keyboard.KEY_TAB) { ICNumericTextFields.cycleFocus(limitPacket, limitTime, destinationKeep); }
		else if (keyCode == Keyboard.KEY_E || keyCode == Keyboard.KEY_ESCAPE) { super.keyTyped(typedChar, 1); }
		else { ICNumericTextFields.typed(typedChar, keyCode, limitPacket, limitTime, destinationKeep); }
	}
}
