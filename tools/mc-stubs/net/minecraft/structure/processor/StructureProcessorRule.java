package net.minecraft.structure.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.rule.AlwaysTruePosRuleTest;
import net.minecraft.structure.rule.PosRuleTest;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.blockentity.PassthroughRuleBlockEntityModifier;
import net.minecraft.structure.rule.blockentity.RuleBlockEntityModifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class StructureProcessorRule {
	public static PassthroughRuleBlockEntityModifier DEFAULT_BLOCK_ENTITY_MODIFIER;
	public static Codec<StructureProcessorRule> CODEC;
	private RuleTest inputPredicate;
	private RuleTest locationPredicate;
	private PosRuleTest positionPredicate;
	private BlockState outputState;
	private RuleBlockEntityModifier blockEntityModifier;
	public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, BlockState state) { throw new UnsupportedOperationException(); }
	public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, PosRuleTest positionPredicate, BlockState state) { throw new UnsupportedOperationException(); }
	public StructureProcessorRule(RuleTest inputPredicate, RuleTest locationPredicate, PosRuleTest positionPredicate, BlockState outputState, RuleBlockEntityModifier blockEntityModifier) { throw new UnsupportedOperationException(); }
	public boolean test(BlockState input, BlockState worldState, BlockPos originalPos, BlockPos currentPos, BlockPos pivot, Random random) { throw new UnsupportedOperationException(); }
	public BlockState getOutputState() { throw new UnsupportedOperationException(); }
	public NbtCompound getOutputNbt(Random random, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public StructureProcessorRule() {}
}
