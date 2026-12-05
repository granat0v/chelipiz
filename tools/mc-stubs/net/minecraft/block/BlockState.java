package net.minecraft.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.fabricmc.fabric.api.block.v1.FabricBlockState;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Property;

public class BlockState extends AbstractBlock.AbstractBlockState implements FabricBlockState {
	public static Codec<BlockState> CODEC;
	public BlockState(Block block, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<BlockState> mapCodec) { throw new UnsupportedOperationException(); }
	protected BlockState asBlockState() { throw new UnsupportedOperationException(); }
	public BlockState() {}
}
