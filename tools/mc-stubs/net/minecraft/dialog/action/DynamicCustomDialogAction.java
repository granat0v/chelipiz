package net.minecraft.dialog.action;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.ClickEvent;
import net.minecraft.util.Identifier;
import java.util.Map;
import java.util.Optional;

public record DynamicCustomDialogAction(Identifier id, Optional<NbtCompound> additions) implements DialogAction {
	public static MapCodec<DynamicCustomDialogAction> CODEC;
	public MapCodec<DynamicCustomDialogAction> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) { throw new UnsupportedOperationException(); }
}
