package net.minecraft.client.session.report.log;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;
import java.util.function.Supplier;

public interface ChatLogEntry {
	public static final Codec<ChatLogEntry> CODEC = null;
	ChatLogEntry.Type getType();
	enum Type implements StringIdentifiable {
		PLAYER, SYSTEM;
		Type() {}
		private String id;
		private Supplier<MapCodec<? extends ChatLogEntry>> codecSupplier;
		Type(String id, Supplier<MapCodec<? extends ChatLogEntry>> codecSupplier) { throw new UnsupportedOperationException(); }
		private MapCodec<? extends ChatLogEntry> getCodec() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
