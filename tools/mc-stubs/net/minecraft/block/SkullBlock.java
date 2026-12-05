package net.minecraft.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RotationPropertyHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import java.util.Map;

public class SkullBlock extends AbstractSkullBlock {
	public static MapCodec<SkullBlock> CODEC;
	public static int MAX_ROTATION_INDEX;
	private static int MAX_ROTATIONS;
	public static IntProperty ROTATION;
	private static VoxelShape SHAPE;
	private static VoxelShape PIGLIN_SHAPE;
	public MapCodec<? extends SkullBlock> getCodec() { throw new UnsupportedOperationException(); }
	public SkullBlock(SkullBlock.SkullType skullType, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	public BlockState getPlacementState(ItemPlacementContext ctx) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected BlockState mirror(BlockState state, BlockMirror mirror) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public interface SkullType extends StringIdentifiable {
		public static final Map<String, SkullBlock.SkullType> TYPES = null;
		public static final Codec<SkullBlock.SkullType> CODEC = null;
	}
	public enum Type implements SkullBlock.SkullType {
		SKELETON, WITHER_SKELETON, PLAYER, ZOMBIE, CREEPER, PIGLIN, DRAGON;
		Type() {}
		private String id;
		Type(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public SkullBlock() {}
}
