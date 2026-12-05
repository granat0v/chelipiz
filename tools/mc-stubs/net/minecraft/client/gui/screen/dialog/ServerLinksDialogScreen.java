package net.minecraft.client.gui.screen.dialog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.DialogButtonData;
import net.minecraft.dialog.action.SimpleDialogAction;
import net.minecraft.dialog.type.ServerLinksDialog;
import net.minecraft.server.ServerLinks;
import net.minecraft.text.ClickEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.stream.Stream;

public class ServerLinksDialogScreen extends ColumnsDialogScreen<ServerLinksDialog> {
	public ServerLinksDialogScreen(Screen parent, ServerLinksDialog dialog, DialogNetworkAccess networkAccess) { throw new UnsupportedOperationException(); }
	protected Stream<DialogActionButtonData> streamActionButtonData(ServerLinksDialog serverLinksDialog, DialogNetworkAccess dialogNetworkAccess) { throw new UnsupportedOperationException(); }
	private static DialogActionButtonData createButton(ServerLinksDialog dialog, ServerLinks.Entry entry) { throw new UnsupportedOperationException(); }
	public ServerLinksDialogScreen() {}
}
