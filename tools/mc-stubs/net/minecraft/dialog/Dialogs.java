package net.minecraft.dialog;

import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.DialogListDialog;
import net.minecraft.dialog.type.ServerLinksDialog;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.DialogTags;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.List;
import java.util.Optional;

public class Dialogs {
	public static RegistryKey<Dialog> SERVER_LINKS;
	public static RegistryKey<Dialog> CUSTOM_OPTIONS;
	public static RegistryKey<Dialog> QUICK_ACTIONS;
	public static int BUTTON_WIDTH;
	private static DialogActionButtonData BACK_BUTTON;
	private static RegistryKey<Dialog> of(String id) { throw new UnsupportedOperationException(); }
	public static void bootstrap(Registerable<Dialog> registry) { throw new UnsupportedOperationException(); }
}
