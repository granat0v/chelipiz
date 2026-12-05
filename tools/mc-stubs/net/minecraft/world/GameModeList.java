package net.minecraft.world;

import com.mojang.serialization.Codec;
import java.util.Arrays;
import java.util.List;

public record GameModeList(List<GameMode> gameModes) {
	public static GameModeList ALL;
	public static GameModeList SURVIVAL_LIKE;
	public static Codec<GameModeList> CODEC;
	public static GameModeList of(GameMode... gameModes) { throw new UnsupportedOperationException(); }
	public boolean contains(GameMode gameMode) { throw new UnsupportedOperationException(); }
}
