package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.Function;

public class ChunkLevelTagRenameFix extends DataFix {
	public ChunkLevelTagRenameFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Typed<?> rename(Typed<?> typed, String oldKey, String newKey) { throw new UnsupportedOperationException(); }
	private static <A>Typed<?> rename(Typed<?> typed, String oldKey, String newKey, Type<A> fieldType) { throw new UnsupportedOperationException(); }
	private static <A>Typed<Pair<String, A>> labelWithChunk(Typed<A> levelTyped) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> mergeChunkData(Typed<?> chunkTyped, Dynamic<T> levelDynamic) { throw new UnsupportedOperationException(); }
	public ChunkLevelTagRenameFix() {}
}
