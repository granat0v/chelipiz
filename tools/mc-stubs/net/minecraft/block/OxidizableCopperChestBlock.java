package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class OxidizableCopperChestBlock extends CopperChestBlock implements Oxidizable {
	public static MapCodec<OxidizableCopperChestBlock> CODEC;
	public MapCodec<OxidizableCopperChestBlock> getCodec() { throw new UnsupportedOperationException(); }
	public OxidizableCopperChestBlock(Oxidizable.OxidationLevel oxidationLevel, SoundEvent openSound, SoundEvent closeSound, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected boolean hasRandomTicks(BlockState state) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public Oxidizable.OxidationLevel getDegradationLevel() { throw new UnsupportedOperationException(); }
	public boolean isWaxed() { throw new UnsupportedOperationException(); }
	public OxidizableCopperChestBlock() {}
}
