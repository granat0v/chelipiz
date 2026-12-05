package net.minecraft.dialog.action;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.text.ClickEvent;
import java.util.Map;
import java.util.Optional;

public record DynamicRunCommandDialogAction(ParsedTemplate template) implements DialogAction {
	public static MapCodec<DynamicRunCommandDialogAction> CODEC;
	public MapCodec<DynamicRunCommandDialogAction> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) { throw new UnsupportedOperationException(); }
}
