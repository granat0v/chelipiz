package net.minecraft.world.gen.treedecorator;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Blocks;
import net.minecraft.block.HangingMossBlock;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.VegetationConfiguredFeatures;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class PaleMossTreeDecorator extends TreeDecorator {
	public static MapCodec<PaleMossTreeDecorator> CODEC;
	private float leavesProbability;
	private float trunkProbability;
	private float groundProbability;
	protected TreeDecoratorType<?> getType() { throw new UnsupportedOperationException(); }
	public PaleMossTreeDecorator(float leavesProbability, float trunkProbability, float groundProbability) { throw new UnsupportedOperationException(); }
	public void generate(TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	private static void decorate(BlockPos pos, TreeDecorator.Generator generator) { throw new UnsupportedOperationException(); }
	public PaleMossTreeDecorator() {}
}
