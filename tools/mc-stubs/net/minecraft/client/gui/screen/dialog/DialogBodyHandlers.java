package net.minecraft.client.gui.screen.dialog;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.DirectionalLayoutWidget;
import net.minecraft.client.gui.widget.ItemStackWidget;
import net.minecraft.client.gui.widget.NarratedMultilineTextWidget;
import net.minecraft.client.gui.widget.Widget;
import net.minecraft.dialog.body.DialogBody;
import net.minecraft.dialog.body.ItemDialogBody;
import net.minecraft.dialog.body.PlainMessageDialogBody;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Style;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DialogBodyHandlers {
	private static Logger LOGGER;
	private static Map<MapCodec<? extends DialogBody>, DialogBodyHandler<?>> DIALOG_BODY_HANDLERS;
	private static <B extends DialogBody>void register(MapCodec<B> dialogBodyCodec, DialogBodyHandler<? super B> dialogBodyHandler) { throw new UnsupportedOperationException(); }
	private static <B extends DialogBody>DialogBodyHandler<B> getHandler(B dialogBody) { throw new UnsupportedOperationException(); }
	public static <B extends DialogBody>Widget createWidget(DialogScreen<?> dialogScreen, B dialogBody) { throw new UnsupportedOperationException(); }
	public static void bootstrap() { throw new UnsupportedOperationException(); }
	static void runActionFromStyle(DialogScreen<?> dialogScreen, Style style) { throw new UnsupportedOperationException(); }
	static class ItemDialogBodyHandler implements DialogBodyHandler<ItemDialogBody> {
		public Widget createWidget(DialogScreen<?> dialogScreen, ItemDialogBody body) { throw new UnsupportedOperationException(); }
	}
	static class PlainMessageDialogBodyHandler implements DialogBodyHandler<PlainMessageDialogBody> {
		public Widget createWidget(DialogScreen<?> dialogScreen, PlainMessageDialogBody body) { throw new UnsupportedOperationException(); }
	}
}
