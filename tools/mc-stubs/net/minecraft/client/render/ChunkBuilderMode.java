package net.minecraft.client.render;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum ChunkBuilderMode {
	NONE, PLAYER_AFFECTED, NEARBY;
	ChunkBuilderMode() {}
	private static IntFunction<ChunkBuilderMode> BY_ID;
	public static Codec<ChunkBuilderMode> CODEC;
	private int id;
	private Text text;
	ChunkBuilderMode(int id, String name) { throw new UnsupportedOperationException(); }
	public Text getText() { throw new UnsupportedOperationException(); }
}
