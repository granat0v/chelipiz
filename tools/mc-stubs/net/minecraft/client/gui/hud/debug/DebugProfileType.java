package net.minecraft.client.gui.hud.debug;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;

public enum DebugProfileType implements StringIdentifiable {
	DEFAULT, PERFORMANCE;
	DebugProfileType() {}
	public static StringIdentifiable.EnumCodec<DebugProfileType> CODEC;
	private String id;
	private String translationKey;
	DebugProfileType(String id, String translationKey) { throw new UnsupportedOperationException(); }
	public String getTranslationKey() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
