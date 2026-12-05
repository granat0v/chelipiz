package net.minecraft.dialog.body;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.util.dynamic.Codecs;
import java.util.Optional;

public record ItemDialogBody(ItemStack item, Optional<PlainMessageDialogBody> description, boolean showDecorations, boolean showTooltip, int width, int height) implements DialogBody {
	public static MapCodec<ItemDialogBody> CODEC;
	public MapCodec<ItemDialogBody> getTypeCodec() { throw new UnsupportedOperationException(); }
}
