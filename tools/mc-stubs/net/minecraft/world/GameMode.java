package net.minecraft.world;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.function.IntFunction;

public enum GameMode implements StringIdentifiable {
	SURVIVAL, CREATIVE, ADVENTURE, SPECTATOR;
	GameMode() {}
	private static int UNKNOWN_INDEX;
	public static GameMode DEFAULT;
	public static StringIdentifiable.EnumCodec<GameMode> CODEC;
	private static IntFunction<GameMode> INDEX_MAPPER;
	public static PacketCodec<ByteBuf, GameMode> PACKET_CODEC;
	public static Codec<GameMode> INDEX_CODEC;
	private int index;
	private String id;
	private Text simpleTranslatableName;
	private Text translatableName;
	GameMode(int index, String id) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public Text getTranslatableName() { throw new UnsupportedOperationException(); }
	public Text getSimpleTranslatableName() { throw new UnsupportedOperationException(); }
	public void setAbilities(PlayerAbilities abilities) { throw new UnsupportedOperationException(); }
	public boolean isBlockBreakingRestricted() { throw new UnsupportedOperationException(); }
	public boolean isCreative() { throw new UnsupportedOperationException(); }
	public boolean isSurvivalLike() { throw new UnsupportedOperationException(); }
	public static GameMode byIndex(int index) { throw new UnsupportedOperationException(); }
	public static GameMode byId(String id) { throw new UnsupportedOperationException(); }
	public static GameMode byId(String id, GameMode fallback) { throw new UnsupportedOperationException(); }
	public static int getId(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public static GameMode getOrNull(int index) { throw new UnsupportedOperationException(); }
	public static boolean isValid(int index) { throw new UnsupportedOperationException(); }
}
