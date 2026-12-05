package net.minecraft.client.option;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum NarratorMode {
	OFF, ALL, CHAT, SYSTEM;
	NarratorMode() {}
	private static IntFunction<NarratorMode> BY_ID;
	public static Codec<NarratorMode> CODEC;
	private int id;
	private Text name;
	NarratorMode(int id, String name) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public static NarratorMode byId(int id) { throw new UnsupportedOperationException(); }
	public boolean shouldNarrateChat() { throw new UnsupportedOperationException(); }
	public boolean shouldNarrateSystem() { throw new UnsupportedOperationException(); }
	public boolean shouldNarrate() { throw new UnsupportedOperationException(); }
}
