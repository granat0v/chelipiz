package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class FlowerBlock extends PlantBlock implements SuspiciousStewIngredient {
	protected static MapCodec<SuspiciousStewEffectsComponent> STEW_EFFECT_CODEC;
	public static MapCodec<FlowerBlock> CODEC;
	private static VoxelShape SHAPE;
	private SuspiciousStewEffectsComponent stewEffects;
	public MapCodec<? extends FlowerBlock> getCodec() { throw new UnsupportedOperationException(); }
	public FlowerBlock(RegistryEntry<StatusEffect> stewEffect, float effectLengthInSeconds, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public FlowerBlock(SuspiciousStewEffectsComponent stewEffects, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected static SuspiciousStewEffectsComponent createStewEffectList(RegistryEntry<StatusEffect> effect, float effectLengthInSeconds) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public SuspiciousStewEffectsComponent getStewEffects() { throw new UnsupportedOperationException(); }
	public StatusEffectInstance getContactEffect() { throw new UnsupportedOperationException(); }
	public FlowerBlock() {}
}
