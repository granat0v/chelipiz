package net.minecraft.dialog.action;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.Registries;
import net.minecraft.text.ClickEvent;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

public interface DialogAction {
	public static final Codec<DialogAction> CODEC = null;
	MapCodec<? extends DialogAction> getCodec();
	Optional<ClickEvent> createClickEvent(Map<String, ValueGetter> valueGetters);
	interface ValueGetter {
		String get();
		NbtElement getAsNbt();
		static Map<String, String> resolveAll(Map<String, ValueGetter> valueGetters) { throw new UnsupportedOperationException(); }
		static ValueGetter of(String value) { throw new UnsupportedOperationException(); }
		static ValueGetter of(Supplier<String> valueSupplier) { throw new UnsupportedOperationException(); }
	}
}
