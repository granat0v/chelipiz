package net.minecraft.structure.pool;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface StructurePoolElementType<P> {
	public static final StructurePoolElementType<SinglePoolElement> SINGLE_POOL_ELEMENT = null;
	public static final StructurePoolElementType<ListPoolElement> LIST_POOL_ELEMENT = null;
	public static final StructurePoolElementType<FeaturePoolElement> FEATURE_POOL_ELEMENT = null;
	public static final StructurePoolElementType<EmptyPoolElement> EMPTY_POOL_ELEMENT = null;
	public static final StructurePoolElementType<LegacySinglePoolElement> LEGACY_SINGLE_POOL_ELEMENT = null;
	MapCodec<P> codec();
	static <P extends StructurePoolElement>StructurePoolElementType<P> register(String id, MapCodec<P> codec) { throw new UnsupportedOperationException(); }
}
