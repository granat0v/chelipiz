package net.minecraft.world.gen.structure;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.structure.MineshaftGenerator;
import net.minecraft.structure.StructurePiecesCollector;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.Heightmap;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Optional;
import java.util.function.IntFunction;

public class MineshaftStructure extends Structure {
	public static MapCodec<MineshaftStructure> CODEC;
	private MineshaftStructure.Type type;
	public MineshaftStructure(Structure.Config config, MineshaftStructure.Type type) { throw new UnsupportedOperationException(); }
	public Optional<Structure.StructurePosition> getStructurePosition(Structure.Context context) { throw new UnsupportedOperationException(); }
	private int addPieces(StructurePiecesCollector collector, Structure.Context context) { throw new UnsupportedOperationException(); }
	public StructureType<?> getType() { throw new UnsupportedOperationException(); }
	public enum Type implements StringIdentifiable {
		NORMAL, MESA;
		Type() {}
		public static Codec<MineshaftStructure.Type> CODEC;
		private static IntFunction<MineshaftStructure.Type> BY_ID;
		private String name;
		private BlockState log;
		private BlockState planks;
		private BlockState fence;
		Type(String name, Block log, Block planks, Block fence) { throw new UnsupportedOperationException(); }
		public static MineshaftStructure.Type byId(int id) { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public BlockState getLog() { throw new UnsupportedOperationException(); }
		public BlockState getPlanks() { throw new UnsupportedOperationException(); }
		public BlockState getFence() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public MineshaftStructure() {}
}
