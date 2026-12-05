package net.minecraft.client.texture;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import java.util.OptionalInt;

public interface Scaling {
	public static final Codec<Scaling> CODEC = null;
	public static final Scaling STRETCH = null;
	Scaling.Type getType();
	record NineSlice(int width, int height, Border border, boolean stretchInner) implements Scaling {
		public static MapCodec<NineSlice> CODEC;
		private static DataResult<NineSlice> validate(NineSlice nineSlice) { throw new UnsupportedOperationException(); }
		public Type getType() { throw new UnsupportedOperationException(); }
		public record Border(int left, int top, int right, int bottom) {
			private static Codec<Border> UNIFORM_SIDE_SIZES_CODEC;
			private static Codec<Border> DIFFERENT_SIDE_SIZES_CODEC;
			static Codec<Border> CODEC;
			private OptionalInt getUniformSideSize() { throw new UnsupportedOperationException(); }
		}
	}
	record Stretch() implements Scaling {
		public static MapCodec<Stretch> CODEC;
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	record Tile(int width, int height) implements Scaling {
		public static MapCodec<Tile> CODEC;
		public Type getType() { throw new UnsupportedOperationException(); }
	}
	enum Type implements StringIdentifiable {
		STRETCH, TILE, NINE_SLICE;
		Type() {}
		public static Codec<Type> CODEC;
		private String name;
		private MapCodec<? extends Scaling> codec;
		Type(String name, MapCodec<? extends Scaling> codec) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public MapCodec<? extends Scaling> getCodec() { throw new UnsupportedOperationException(); }
	}
}
