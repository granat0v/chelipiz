package net.minecraft.world.gen;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import net.minecraft.world.dimension.DimensionType;
import java.util.function.Function;

public interface YOffset {
	public static final Codec<YOffset> OFFSET_CODEC = null;
	public static final YOffset BOTTOM = null;
	public static final YOffset TOP = null;
	static YOffset fixed(int offset) { throw new UnsupportedOperationException(); }
	static YOffset aboveBottom(int offset) { throw new UnsupportedOperationException(); }
	static YOffset belowTop(int offset) { throw new UnsupportedOperationException(); }
	static YOffset getBottom() { throw new UnsupportedOperationException(); }
	static YOffset getTop() { throw new UnsupportedOperationException(); }
	private static YOffset fromEither(Either<Fixed, Either<AboveBottom, BelowTop>> either) { throw new UnsupportedOperationException(); }
	private static Either<Fixed, Either<AboveBottom, BelowTop>> toEither(YOffset yOffset) { throw new UnsupportedOperationException(); }
	int getY(HeightContext context);
	record AboveBottom(int offset) implements YOffset {
		public static Codec<AboveBottom> CODEC;
		public int getY(HeightContext context) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	record BelowTop(int offset) implements YOffset {
		public static Codec<BelowTop> CODEC;
		public int getY(HeightContext context) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	record Fixed(int y) implements YOffset {
		public static Codec<Fixed> CODEC;
		public int getY(HeightContext context) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
}
