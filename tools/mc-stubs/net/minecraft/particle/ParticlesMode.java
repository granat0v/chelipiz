package net.minecraft.particle;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum ParticlesMode {
	ALL, DECREASED, MINIMAL;
	ParticlesMode() {}
	private static IntFunction<ParticlesMode> BY_ID;
	public static Codec<ParticlesMode> CODEC;
	private int id;
	private Text text;
	ParticlesMode(int id, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
}
