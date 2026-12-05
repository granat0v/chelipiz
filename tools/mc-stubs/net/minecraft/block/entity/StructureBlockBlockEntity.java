package net.minecraft.block.entity;

import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.StructureBlock;
import net.minecraft.block.enums.StructureBlockMode;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.structure.processor.BlockRotStructureProcessor;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public class StructureBlockBlockEntity extends BlockEntity implements StructureBoxRendering {
	private static int DEFAULT_AUTHOR_MAX_LENGTH;
	public static int MAX_STRUCTURE_SIZE;
	public static int MAX_STRUCTURE_OFFSET;
	public static String AUTHOR_KEY;
	private static String DEFAULT_AUTHOR;
	private static String DEFAULT_METADATA;
	private static BlockPos DEFAULT_OFFSET;
	private static Vec3i DEFAULT_SIZE;
	private static BlockRotation DEFAULT_ROTATION;
	private static BlockMirror DEFAULT_MIRROR;
	private static boolean DEFAULT_IGNORE_ENTITIES;
	private static boolean DEFAULT_STRICT;
	private static boolean DEFAULT_POWERED;
	private static boolean DEFAULT_SHOW_AIR;
	private static boolean DEFAULT_SHOW_BOUNDING_BOX;
	private static float DEFAULT_INTEGRITY;
	private static long DEFAULT_SEED;
	private Identifier templateName;
	private String author;
	private String metadata;
	private BlockPos offset;
	private Vec3i size;
	private BlockMirror mirror;
	private BlockRotation rotation;
	private StructureBlockMode mode;
	private boolean ignoreEntities;
	private boolean strict;
	private boolean powered;
	private boolean showAir;
	private boolean showBoundingBox;
	private float integrity;
	private long seed;
	public StructureBlockBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	private void updateBlockMode() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public boolean openScreen(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public String getTemplateName() { throw new UnsupportedOperationException(); }
	public boolean hasStructureName() { throw new UnsupportedOperationException(); }
	public void setTemplateName(String templateName) { throw new UnsupportedOperationException(); }
	public void setTemplateName(Identifier templateName) { throw new UnsupportedOperationException(); }
	public void setAuthor(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public BlockPos getOffset() { throw new UnsupportedOperationException(); }
	public void setOffset(BlockPos offset) { throw new UnsupportedOperationException(); }
	public Vec3i getSize() { throw new UnsupportedOperationException(); }
	public void setSize(Vec3i size) { throw new UnsupportedOperationException(); }
	public BlockMirror getMirror() { throw new UnsupportedOperationException(); }
	public void setMirror(BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public void setRotation(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public String getMetadata() { throw new UnsupportedOperationException(); }
	public void setMetadata(String metadata) { throw new UnsupportedOperationException(); }
	public StructureBlockMode getMode() { throw new UnsupportedOperationException(); }
	public void setMode(StructureBlockMode mode) { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreEntities() { throw new UnsupportedOperationException(); }
	public boolean isStrict() { throw new UnsupportedOperationException(); }
	public void setIgnoreEntities(boolean ignoreEntities) { throw new UnsupportedOperationException(); }
	public void setStrict(boolean strict) { throw new UnsupportedOperationException(); }
	public float getIntegrity() { throw new UnsupportedOperationException(); }
	public void setIntegrity(float integrity) { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public void setSeed(long seed) { throw new UnsupportedOperationException(); }
	public boolean detectStructureSize() { throw new UnsupportedOperationException(); }
	private Stream<BlockPos> streamCornerPos(BlockPos start, BlockPos end) { throw new UnsupportedOperationException(); }
	private static Optional<BlockBox> getStructureBox(BlockPos pos, Stream<BlockPos> corners) { throw new UnsupportedOperationException(); }
	public boolean saveStructure() { throw new UnsupportedOperationException(); }
	public boolean saveStructure(boolean toDisk) { throw new UnsupportedOperationException(); }
	public static boolean saveStructure(ServerWorld world, Identifier templateId, BlockPos start, Vec3i size, boolean ignoreEntities, String author, boolean toDisk, List<Block> list) { throw new UnsupportedOperationException(); }
	public static Random createRandom(long seed) { throw new UnsupportedOperationException(); }
	public boolean loadAndTryPlaceStructure(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean loadStructure(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void loadStructure(StructureTemplate template) { throw new UnsupportedOperationException(); }
	public void loadAndPlaceStructure(ServerWorld world) { throw new UnsupportedOperationException(); }
	private StructureTemplate getStructureTemplate(ServerWorld world) { throw new UnsupportedOperationException(); }
	private void loadAndPlaceStructure(ServerWorld world, StructureTemplate template) { throw new UnsupportedOperationException(); }
	public void unloadStructure() { throw new UnsupportedOperationException(); }
	public boolean isStructureAvailable() { throw new UnsupportedOperationException(); }
	public boolean isPowered() { throw new UnsupportedOperationException(); }
	public void setPowered(boolean powered) { throw new UnsupportedOperationException(); }
	public boolean shouldShowAir() { throw new UnsupportedOperationException(); }
	public void setShowAir(boolean showAir) { throw new UnsupportedOperationException(); }
	public boolean shouldShowBoundingBox() { throw new UnsupportedOperationException(); }
	public void setShowBoundingBox(boolean showBoundingBox) { throw new UnsupportedOperationException(); }
	public StructureBoxRendering.RenderMode getRenderMode() { throw new UnsupportedOperationException(); }
	public StructureBoxRendering.StructureBox getStructureBox() { throw new UnsupportedOperationException(); }
	public enum Action {
		UPDATE_DATA, SAVE_AREA, LOAD_AREA, SCAN_AREA;
	}
	public StructureBlockBlockEntity() {}
}
