package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.type.SimpleDialog;
import org.jspecify.annotations.Nullable;

public class SimpleDialogScreen<T> extends DialogScreen<T> {
	public SimpleDialogScreen(Screen parent, T dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected void initHeaderAndFooter(ThreePartsLayoutWidget threePartsLayoutWidget, DialogControls dialogControls, T simpleDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	public SimpleDialogScreen() {}
}
