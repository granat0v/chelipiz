package net.minecraft.dialog;

import com.mojang.serialization.MapCodec;
import net.minecraft.dialog.type.ConfirmationDialog;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.DialogListDialog;
import net.minecraft.dialog.type.MultiActionDialog;
import net.minecraft.dialog.type.NoticeDialog;
import net.minecraft.dialog.type.ServerLinksDialog;
import net.minecraft.registry.Registry;

public class DialogTypes {
	public static MapCodec<? extends Dialog> registerAndGetDefault(Registry<MapCodec<? extends Dialog>> registry) { throw new UnsupportedOperationException(); }
}
