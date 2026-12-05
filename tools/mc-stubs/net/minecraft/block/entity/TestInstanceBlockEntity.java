package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.data.DataWriter;
import net.minecraft.data.dev.NbtProvider;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.command.TestCommand;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.test.*;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.*;
import net.minecraft.util.path.PathUtil;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class TestInstanceBlockEntity extends BlockEntity implements BeamEmitter, StructureBoxRendering {
	private static Text INVALID_TEST_TEXT;
	private static List<BeamEmitter.BeamSegment> CLEARED_BEAM_SEGMENTS;
	private static List<BeamEmitter.BeamSegment> RUNNING_BEAM_SEGMENTS;
	private static List<BeamEmitter.BeamSegment> SUCCESS_BEAM_SEGMENTS;
	private static List<BeamEmitter.BeamSegment> REQUIRED_FAIL_BEAM_SEGMENTS;
	private static List<BeamEmitter.BeamSegment> OPTIONAL_FAIL_BEAM_SEGMENTS;
	private static Vec3i STRUCTURE_OFFSET;
	private TestInstanceBlockEntity.Data data;
	private List<TestInstanceBlockEntity.Error> errors;
	public TestInstanceBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void setData(Data data) { throw new UnsupportedOperationException(); }
	public static Optional<Vec3i> getStructureSize(ServerWorld world, RegistryKey<TestInstance> testInstance) { throw new UnsupportedOperationException(); }
	public BlockBox getBlockBox() { throw new UnsupportedOperationException(); }
	public Box getBox() { throw new UnsupportedOperationException(); }
	private static Optional<StructureTemplate> getStructureTemplate(ServerWorld world, RegistryKey<TestInstance> testInstance) { throw new UnsupportedOperationException(); }
	public Optional<RegistryKey<TestInstance>> getTestKey() { throw new UnsupportedOperationException(); }
	public Text getTestName() { throw new UnsupportedOperationException(); }
	private Optional<RegistryEntry.Reference<TestInstance>> getTestEntry() { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreEntities() { throw new UnsupportedOperationException(); }
	public Vec3i getSize() { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public Optional<Text> getErrorMessage() { throw new UnsupportedOperationException(); }
	public void setErrorMessage(Text errorMessage) { throw new UnsupportedOperationException(); }
	public void setFinished() { throw new UnsupportedOperationException(); }
	public void setRunning() { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public StructureBoxRendering.RenderMode getRenderMode() { throw new UnsupportedOperationException(); }
	public BlockPos getStructurePos() { throw new UnsupportedOperationException(); }
	public static BlockPos getStructurePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public StructureBoxRendering.StructureBox getStructureBox() { throw new UnsupportedOperationException(); }
	public List<BeamEmitter.BeamSegment> getBeamSegments() { throw new UnsupportedOperationException(); }
	private Vec3i getTransformedSize() { throw new UnsupportedOperationException(); }
	public void reset(Consumer<Text> messageConsumer) { throw new UnsupportedOperationException(); }
	public Optional<Identifier> saveStructure(Consumer<Text> messageConsumer) { throw new UnsupportedOperationException(); }
	public boolean export(Consumer<Text> messageConsumer) { throw new UnsupportedOperationException(); }
	public static boolean exportData(ServerWorld world, Identifier structureId, Consumer<Text> messageConsumer) { throw new UnsupportedOperationException(); }
	public void start(Consumer<Text> messageConsumer) { throw new UnsupportedOperationException(); }
	public boolean placeStructure() { throw new UnsupportedOperationException(); }
	private void placeStructure(ServerWorld world, StructureTemplate template) { throw new UnsupportedOperationException(); }
	private void discardEntities() { throw new UnsupportedOperationException(); }
	private void setChunksForced() { throw new UnsupportedOperationException(); }
	public BlockPos getStartPos() { throw new UnsupportedOperationException(); }
	public void placeBarriers() { throw new UnsupportedOperationException(); }
	public void clearBarriers() { throw new UnsupportedOperationException(); }
	public void forEachPos(Consumer<BlockPos> posConsumer) { throw new UnsupportedOperationException(); }
	public void addError(BlockPos pos, Text message) { throw new UnsupportedOperationException(); }
	public void clearErrors() { throw new UnsupportedOperationException(); }
	public List<Error> getErrors() { throw new UnsupportedOperationException(); }
	public record Data(Optional<RegistryKey<TestInstance>> test, Vec3i size, BlockRotation rotation, boolean ignoreEntities, Status status, Optional<Text> errorMessage) {
		public static Codec<Data> CODEC;
		public static PacketCodec<RegistryByteBuf, Data> PACKET_CODEC;
		public Data withSize(Vec3i size) { throw new UnsupportedOperationException(); }
		public Data withStatus(Status status) { throw new UnsupportedOperationException(); }
		public Data withErrorMessage(Text errorMessage) { throw new UnsupportedOperationException(); }
	}
	public record Error(BlockPos pos, Text text) {
		public static Codec<Error> CODEC;
		public static Codec<List<Error>> LIST_CODEC;
	}
	public enum Status implements StringIdentifiable {
		CLEARED, RUNNING, FINISHED;
		Status() {}
		private static IntFunction<Status> INDEX_MAPPER;
		public static Codec<Status> CODEC;
		public static PacketCodec<ByteBuf, Status> PACKET_CODEC;
		private String id;
		private int index;
		Status(String id, int index) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public static Status fromIndex(int index) { throw new UnsupportedOperationException(); }
	}
	public TestInstanceBlockEntity() {}
}
