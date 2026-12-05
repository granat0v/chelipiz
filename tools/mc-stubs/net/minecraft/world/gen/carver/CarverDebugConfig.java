package net.minecraft.world.gen.carver;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;

public class CarverDebugConfig {
	public static CarverDebugConfig DEFAULT;
	public static Codec<CarverDebugConfig> CODEC;
	private boolean debugMode;
	private BlockState airState;
	private BlockState waterState;
	private BlockState lavaState;
	private BlockState barrierState;
	public CarverDebugConfig(boolean debugMode, BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) { throw new UnsupportedOperationException(); }
	public static CarverDebugConfig create(boolean debugMode, BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) { throw new UnsupportedOperationException(); }
	public static CarverDebugConfig create(BlockState airState, BlockState waterState, BlockState lavaState, BlockState barrierState) { throw new UnsupportedOperationException(); }
	public static CarverDebugConfig create(boolean debugMode, BlockState debugState) { throw new UnsupportedOperationException(); }
	public boolean isDebugMode() { throw new UnsupportedOperationException(); }
	public BlockState getAirState() { throw new UnsupportedOperationException(); }
	public BlockState getWaterState() { throw new UnsupportedOperationException(); }
	public BlockState getLavaState() { throw new UnsupportedOperationException(); }
	public BlockState getBarrierState() { throw new UnsupportedOperationException(); }
	public CarverDebugConfig() {}
}
