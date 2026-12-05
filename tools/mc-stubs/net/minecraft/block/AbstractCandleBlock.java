package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.Explosion;
import org.jspecify.annotations.Nullable;
import java.util.function.BiConsumer;

public abstract class AbstractCandleBlock extends Block {
	public static int LUMINANCE_PER_CANDLE;
	public static BooleanProperty LIT;
	private static float SMOKE_CHANCE;
	private static float SOUND_CHANCE;
	private static int BLOCK_UPDATE_FLAGS;
	public AbstractCandleBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends AbstractCandleBlock> getCodec();
	protected abstract Iterable<Vec3d> getParticleOffsets(BlockState state);
	public static boolean isLitCandle(BlockState state) { throw new UnsupportedOperationException(); }
	protected void onProjectileHit(World world, BlockState state, BlockHitResult hit, ProjectileEntity projectile) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static void extinguish(PlayerEntity player, BlockState state, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onExploded(BlockState state, ServerWorld world, BlockPos pos, Explosion explosion, BiConsumer<ItemStack, BlockPos> stackMerger) { throw new UnsupportedOperationException(); }
	private static void setLit(WorldAccess world, BlockState state, BlockPos pos, boolean lit) { throw new UnsupportedOperationException(); }
	private static void spawnCandleParticles(World world, Vec3d position, Random random) { throw new UnsupportedOperationException(); }
	public AbstractCandleBlock() {}
}
