package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.type.ColumnsDialog;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Stream;

public abstract class ColumnsDialogScreen<T> extends DialogScreen<T> {
	public static int COLUMN_SPACING;
	public ColumnsDialogScreen(Screen parent, T dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected void initBody(DirectionalLayoutWidget directionalLayoutWidget, DialogControls dialogControls, T columnsDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	protected abstract Stream<DialogActionButtonData> streamActionButtonData(T dialog, DialogNetworkAccess networkAccess);
	protected void initHeaderAndFooter(ThreePartsLayoutWidget threePartsLayoutWidget, DialogControls dialogControls, T columnsDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	public ColumnsDialogScreen() {}
}
