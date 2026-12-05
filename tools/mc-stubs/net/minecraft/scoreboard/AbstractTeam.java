package net.minecraft.scoreboard;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import org.jspecify.annotations.Nullable;
import java.util.Collection;
import java.util.function.IntFunction;

public abstract class AbstractTeam {
	public boolean isEqual(AbstractTeam team) { throw new UnsupportedOperationException(); }
	public abstract String getName();
	public abstract MutableText decorateName(Text name);
	public abstract boolean shouldShowFriendlyInvisibles();
	public abstract boolean isFriendlyFireAllowed();
	public abstract VisibilityRule getNameTagVisibilityRule();
	public abstract Formatting getColor();
	public abstract Collection<String> getPlayerList();
	public abstract VisibilityRule getDeathMessageVisibilityRule();
	public abstract CollisionRule getCollisionRule();
	public enum CollisionRule implements StringIdentifiable {
		ALWAYS, NEVER, PUSH_OTHER_TEAMS, PUSH_OWN_TEAM;
		CollisionRule() {}
		public static Codec<CollisionRule> CODEC;
		private static IntFunction<CollisionRule> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, CollisionRule> PACKET_CODEC;
		public String name;
		public int index;
		CollisionRule(String name, int index) { throw new UnsupportedOperationException(); }
		public Text getDisplayName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public enum VisibilityRule implements StringIdentifiable {
		ALWAYS, NEVER, HIDE_FOR_OTHER_TEAMS, HIDE_FOR_OWN_TEAM;
		VisibilityRule() {}
		public static Codec<VisibilityRule> CODEC;
		private static IntFunction<VisibilityRule> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, VisibilityRule> PACKET_CODEC;
		public String name;
		public int index;
		VisibilityRule(String name, int index) { throw new UnsupportedOperationException(); }
		public Text getDisplayName() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
