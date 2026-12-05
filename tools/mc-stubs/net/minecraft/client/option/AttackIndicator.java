package net.minecraft.client.option;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum AttackIndicator {
	OFF, CROSSHAIR, HOTBAR;
	AttackIndicator() {}
	private static IntFunction<AttackIndicator> BY_ID;
	public static Codec<AttackIndicator> CODEC;
	private int id;
	private Text text;
	AttackIndicator(int id, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
}
