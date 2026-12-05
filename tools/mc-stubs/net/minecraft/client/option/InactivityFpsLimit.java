package net.minecraft.client.option;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;

public enum InactivityFpsLimit implements StringIdentifiable {
	MINIMIZED, AFK;
	InactivityFpsLimit() {}
	public static Codec<InactivityFpsLimit> CODEC;
	private String name;
	private Text text;
	InactivityFpsLimit(String name, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
