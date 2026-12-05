package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.SkullBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SkullBlockEntity extends BlockEntity {
	private static String PROFILE_NBT_KEY;
	private static String NOTE_BLOCK_SOUND_NBT_KEY;
	private static String CUSTOM_NAME_NBT_KEY;
	private ProfileComponent owner;
	private Identifier noteBlockSound;
	private int poweredTicks;
	private boolean powered;
	private Text customName;
	public SkullBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, SkullBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public float getPoweredTicks(float tickProgress) { throw new UnsupportedOperationException(); }
	public ProfileComponent getOwner() { throw new UnsupportedOperationException(); }
	public Identifier getNoteBlockSound() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public SkullBlockEntity() {}
}
