package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.JigsawBlock;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.pool.StructurePool;
import net.minecraft.structure.pool.StructurePoolBasedGenerator;
import net.minecraft.structure.pool.StructurePools;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;

public class JigsawBlockEntity extends BlockEntity {
	public static Codec<RegistryKey<StructurePool>> STRUCTURE_POOL_KEY_CODEC;
	public static Identifier DEFAULT_NAME;
	public static String DEFAULT_FINAL_STATE;
	public static String TARGET_KEY;
	public static String POOL_KEY;
	public static String JOINT_KEY;
	public static String PLACEMENT_PRIORITY_KEY;
	public static String SELECTION_PRIORITY_KEY;
	public static String NAME_KEY;
	public static String FINAL_STATE_KEY;
	private Identifier name;
	private Identifier target;
	private RegistryKey<StructurePool> pool;
	private Joint joint;
	private String finalState;
	private int placementPriority;
	private int selectionPriority;
	public JigsawBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Identifier getName() { throw new UnsupportedOperationException(); }
	public Identifier getTarget() { throw new UnsupportedOperationException(); }
	public RegistryKey<StructurePool> getPool() { throw new UnsupportedOperationException(); }
	public String getFinalState() { throw new UnsupportedOperationException(); }
	public Joint getJoint() { throw new UnsupportedOperationException(); }
	public int getPlacementPriority() { throw new UnsupportedOperationException(); }
	public int getSelectionPriority() { throw new UnsupportedOperationException(); }
	public void setName(Identifier name) { throw new UnsupportedOperationException(); }
	public void setTarget(Identifier target) { throw new UnsupportedOperationException(); }
	public void setPool(RegistryKey<StructurePool> pool) { throw new UnsupportedOperationException(); }
	public void setFinalState(String finalState) { throw new UnsupportedOperationException(); }
	public void setJoint(Joint joint) { throw new UnsupportedOperationException(); }
	public void setPlacementPriority(int placementPriority) { throw new UnsupportedOperationException(); }
	public void setSelectionPriority(int selectionPriority) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void generate(ServerWorld world, int maxDepth, boolean keepJigsaws) { throw new UnsupportedOperationException(); }
	public enum Joint implements StringIdentifiable {
		ROLLABLE, ALIGNED;
		Joint() {}
		public static StringIdentifiable.EnumCodec<JigsawBlockEntity.Joint> CODEC;
		private String name;
		Joint(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public Text asText() { throw new UnsupportedOperationException(); }
	}
	public JigsawBlockEntity() {}
}
