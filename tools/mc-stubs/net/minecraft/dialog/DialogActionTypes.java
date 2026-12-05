package net.minecraft.dialog;

import com.mojang.serialization.MapCodec;
import net.minecraft.dialog.action.DialogAction;
import net.minecraft.dialog.action.DynamicCustomDialogAction;
import net.minecraft.dialog.action.DynamicRunCommandDialogAction;
import net.minecraft.dialog.action.SimpleDialogAction;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class DialogActionTypes {
	public static MapCodec<? extends DialogAction> registerAndGetDefault(Registry<MapCodec<? extends DialogAction>> registry) { throw new UnsupportedOperationException(); }
}
