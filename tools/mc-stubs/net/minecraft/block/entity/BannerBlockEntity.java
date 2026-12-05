package net.minecraft.block.entity;

import net.minecraft.block.AbstractBannerBlock;
import net.minecraft.block.BannerBlock;
import net.minecraft.block.BlockState;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BannerPatternsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Nameable;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;

public class BannerBlockEntity extends BlockEntity implements Nameable {
	public static int MAX_PATTERN_COUNT;
	private static String PATTERNS_KEY;
	private static Text BLOCK_NAME;
	private Text customName;
	private DyeColor baseColor;
	private BannerPatternsComponent patterns;
	public BannerBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BannerBlockEntity(BlockPos pos, BlockState state, DyeColor baseColor) { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public BannerPatternsComponent getPatterns() { throw new UnsupportedOperationException(); }
	public ItemStack getPickStack() { throw new UnsupportedOperationException(); }
	public DyeColor getColorForState() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public BannerBlockEntity() {}
}
