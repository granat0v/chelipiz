package net.minecraft.dialog.action;

import com.mojang.serialization.MapCodec;
import net.minecraft.text.ClickEvent;
import net.minecraft.util.Util;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;

public record SimpleDialogAction(ClickEvent value) implements DialogAction {
	public static Map<ClickEvent.Action, MapCodec<SimpleDialogAction>> CODECS;
	public MapCodec<SimpleDialogAction> getCodec() { throw new UnsupportedOperationException(); }
	public Optional<ClickEvent> createClickEvent(Map<String, DialogAction.ValueGetter> valueGetters) { throw new UnsupportedOperationException(); }
}
