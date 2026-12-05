package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;

public enum DebugHudEntryVisibility implements StringIdentifiable {
	ALWAYS_ON, IN_OVERLAY, NEVER;
	DebugHudEntryVisibility() {}
	public static StringIdentifiable.EnumCodec<DebugHudEntryVisibility> CODEC;
	private String id;
	DebugHudEntryVisibility(String id) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
