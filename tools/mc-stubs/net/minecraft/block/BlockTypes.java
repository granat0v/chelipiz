package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import java.util.function.Function;

public final class BlockTypes {
	public static MapCodec<Block> CODEC;
	public BlockTypes() { throw new UnsupportedOperationException(); }
	public static MapCodec<? extends Block> registerAndGetDefault(Registry<MapCodec<? extends Block>> registry) { throw new UnsupportedOperationException(); }
}
