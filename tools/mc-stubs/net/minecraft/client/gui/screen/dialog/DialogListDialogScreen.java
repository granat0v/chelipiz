package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogButtonData;
import net.minecraft.dialog.action.SimpleDialogAction;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.DialogListDialog;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.ClickEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.stream.Stream;

public class DialogListDialogScreen extends ColumnsDialogScreen<DialogListDialog> {
	public DialogListDialogScreen(Screen parent, DialogListDialog dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected Stream<DialogActionButtonData> streamActionButtonData(DialogListDialog dialogListDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	private static DialogActionButtonData createButton(DialogListDialog dialog, RegistryEntry<Dialog> entry) { throw new UnsupportedOperationException(); }
	public DialogListDialogScreen() {}
}
