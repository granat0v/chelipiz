package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.type.MultiActionDialog;
import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public class MultiActionDialogScreen extends ColumnsDialogScreen<MultiActionDialog> {
	public MultiActionDialogScreen(Screen parent, MultiActionDialog dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected Stream<DialogActionButtonData> streamActionButtonData(MultiActionDialog multiActionDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	public MultiActionDialogScreen() {}
}
