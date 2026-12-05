package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.block.WireOrientation;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;

public class NoteBlock extends Block {
	public static MapCodec<NoteBlock> CODEC;
	public static EnumProperty<NoteBlockInstrument> INSTRUMENT;
	public static BooleanProperty POWERED;
	public static IntProperty NOTE;
	public static int NOTES_PER_SEMITONE;
	public MapCodec<NoteBlock> getCodec() { throw new UnsupportedOperationException(); }
	public NoteBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	private BlockState getStateWithInstrument(WorldView world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, WireOrientation wireOrientation, boolean notify) { throw new UnsupportedOperationException(); }
	private void playNote(Entity entity, BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected ActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) { throw new UnsupportedOperationException(); }
	protected void onBlockBreakStart(BlockState state, World world, BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public static float getNotePitch(int note) { throw new UnsupportedOperationException(); }
	protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) { throw new UnsupportedOperationException(); }
	private Identifier getCustomSound(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public NoteBlock() {}
}
