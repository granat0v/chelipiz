package net.minecraft.block.entity;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Stainable;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.ContainerLock;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Nameable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class BeaconBlockEntity extends BlockEntity implements NamedScreenHandlerFactory, Nameable, BeamEmitter {
	private static int MAX_LEVEL;
	public static List<List<RegistryEntry<StatusEffect>>> EFFECTS_BY_LEVEL;
	private static Set<RegistryEntry<StatusEffect>> EFFECTS;
	public static int LEVEL_PROPERTY_INDEX;
	public static int PRIMARY_PROPERTY_INDEX;
	public static int SECONDARY_PROPERTY_INDEX;
	public static int PROPERTY_COUNT;
	private static int MAX_BEAM_BLOCKS_PER_TICK;
	private static Text CONTAINER_NAME_TEXT;
	private static String PRIMARY_EFFECT_NBT_KEY;
	private static String SECONDARY_EFFECT_NBT_KEY;
	public List<BeamEmitter.BeamSegment> beamSegments;
	private List<BeamEmitter.BeamSegment> pendingBeamSegments;
	public int level;
	private int minY;
	public RegistryEntry<StatusEffect> primary;
	public RegistryEntry<StatusEffect> secondary;
	private Text customName;
	private ContainerLock lock;
	private PropertyDelegate propertyDelegate;
	static RegistryEntry<StatusEffect> getEffectOrNull(RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	public BeaconBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, BeaconBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static int updateLevel(World world, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void markRemoved() { throw new UnsupportedOperationException(); }
	private static void applyPlayerEffects(World world, BlockPos pos, int beaconLevel, RegistryEntry<StatusEffect> primaryEffect, RegistryEntry<StatusEffect> secondaryEffect) { throw new UnsupportedOperationException(); }
	public static void playSound(World world, BlockPos pos, SoundEvent sound) { throw new UnsupportedOperationException(); }
	public List<BeamEmitter.BeamSegment> getBeamSegments() { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	private static void writeStatusEffect(WriteView view, String key, RegistryEntry<StatusEffect> effect) { throw new UnsupportedOperationException(); }
	private static RegistryEntry<StatusEffect> readStatusEffect(ReadView view, String key) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setCustomName(Text customName) { throw new UnsupportedOperationException(); }
	public Text getCustomName() { throw new UnsupportedOperationException(); }
	public ScreenHandler createMenu(int syncId, PlayerInventory playerInventory, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public Text getDisplayName() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public void setWorld(World world) { throw new UnsupportedOperationException(); }
	public BeaconBlockEntity() {}
}
