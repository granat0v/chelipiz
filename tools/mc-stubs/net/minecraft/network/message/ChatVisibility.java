package net.minecraft.network.message;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum ChatVisibility {
	FULL, SYSTEM, HIDDEN;
	ChatVisibility() {}
	private static IntFunction<ChatVisibility> BY_ID;
	public static Codec<ChatVisibility> CODEC;
	private int id;
	private Text text;
	ChatVisibility(int id, String translationKey) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
}
