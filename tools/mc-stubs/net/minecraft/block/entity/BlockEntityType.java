package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityType;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Set;

public class BlockEntityType<T> implements FabricBlockEntityType {
	private static Logger LOGGER;
	public static BlockEntityType<FurnaceBlockEntity> FURNACE;
	public static BlockEntityType<ChestBlockEntity> CHEST;
	public static BlockEntityType<TrappedChestBlockEntity> TRAPPED_CHEST;
	public static BlockEntityType<EnderChestBlockEntity> ENDER_CHEST;
	public static BlockEntityType<JukeboxBlockEntity> JUKEBOX;
	public static BlockEntityType<DispenserBlockEntity> DISPENSER;
	public static BlockEntityType<DropperBlockEntity> DROPPER;
	public static BlockEntityType<SignBlockEntity> SIGN;
	public static BlockEntityType<HangingSignBlockEntity> HANGING_SIGN;
	public static BlockEntityType<MobSpawnerBlockEntity> MOB_SPAWNER;
	public static BlockEntityType<CreakingHeartBlockEntity> CREAKING_HEART;
	public static BlockEntityType<PistonBlockEntity> PISTON;
	public static BlockEntityType<BrewingStandBlockEntity> BREWING_STAND;
	public static BlockEntityType<EnchantingTableBlockEntity> ENCHANTING_TABLE;
	public static BlockEntityType<EndPortalBlockEntity> END_PORTAL;
	public static BlockEntityType<BeaconBlockEntity> BEACON;
	public static BlockEntityType<SkullBlockEntity> SKULL;
	public static BlockEntityType<DaylightDetectorBlockEntity> DAYLIGHT_DETECTOR;
	public static BlockEntityType<HopperBlockEntity> HOPPER;
	public static BlockEntityType<ComparatorBlockEntity> COMPARATOR;
	public static BlockEntityType<BannerBlockEntity> BANNER;
	public static BlockEntityType<StructureBlockBlockEntity> STRUCTURE_BLOCK;
	public static BlockEntityType<EndGatewayBlockEntity> END_GATEWAY;
	public static BlockEntityType<CommandBlockBlockEntity> COMMAND_BLOCK;
	public static BlockEntityType<ShulkerBoxBlockEntity> SHULKER_BOX;
	public static BlockEntityType<BedBlockEntity> BED;
	public static BlockEntityType<ConduitBlockEntity> CONDUIT;
	public static BlockEntityType<BarrelBlockEntity> BARREL;
	public static BlockEntityType<SmokerBlockEntity> SMOKER;
	public static BlockEntityType<BlastFurnaceBlockEntity> BLAST_FURNACE;
	public static BlockEntityType<LecternBlockEntity> LECTERN;
	public static BlockEntityType<BellBlockEntity> BELL;
	public static BlockEntityType<JigsawBlockEntity> JIGSAW;
	public static BlockEntityType<CampfireBlockEntity> CAMPFIRE;
	public static BlockEntityType<BeehiveBlockEntity> BEEHIVE;
	public static BlockEntityType<SculkSensorBlockEntity> SCULK_SENSOR;
	public static BlockEntityType<CalibratedSculkSensorBlockEntity> CALIBRATED_SCULK_SENSOR;
	public static BlockEntityType<SculkCatalystBlockEntity> SCULK_CATALYST;
	public static BlockEntityType<SculkShriekerBlockEntity> SCULK_SHRIEKER;
	public static BlockEntityType<ChiseledBookshelfBlockEntity> CHISELED_BOOKSHELF;
	public static BlockEntityType<ShelfBlockEntity> SHELF;
	public static BlockEntityType<BrushableBlockEntity> BRUSHABLE_BLOCK;
	public static BlockEntityType<DecoratedPotBlockEntity> DECORATED_POT;
	public static BlockEntityType<CrafterBlockEntity> CRAFTER;
	public static BlockEntityType<TrialSpawnerBlockEntity> TRIAL_SPAWNER;
	public static BlockEntityType<VaultBlockEntity> VAULT;
	public static BlockEntityType<TestBlockEntity> TEST_BLOCK;
	public static BlockEntityType<TestInstanceBlockEntity> TEST_INSTANCE_BLOCK;
	public static BlockEntityType<CopperGolemStatueBlockEntity> COPPER_GOLEM_STATUE;
	private static Set<BlockEntityType<?>> POTENTIALLY_EXECUTES_COMMANDS;
	private BlockEntityType.BlockEntityFactory<? extends T> factory;
	private Set<Block> blocks;
	private RegistryEntry.Reference<BlockEntityType<?>> registryEntry;
	public static Identifier getId(BlockEntityType<?> type) { throw new UnsupportedOperationException(); }
	private static <T extends BlockEntity>BlockEntityType<T> create(String id, BlockEntityType.BlockEntityFactory<? extends T> factory, Block... blocks) { throw new UnsupportedOperationException(); }
	public BlockEntityType(BlockEntityType.BlockEntityFactory<? extends T> factory, Set<Block> blocks) { throw new UnsupportedOperationException(); }
	public T instantiate(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean supports(BlockState state) { throw new UnsupportedOperationException(); }
	public RegistryEntry.Reference<BlockEntityType<?>> getRegistryEntry() { throw new UnsupportedOperationException(); }
	public T get(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean canPotentiallyExecuteCommands() { throw new UnsupportedOperationException(); }
	interface BlockEntityFactory<T> {
		T create(BlockPos pos, BlockState state);
	}
	public BlockEntityType() {}
}
