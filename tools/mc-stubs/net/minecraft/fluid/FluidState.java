package net.minecraft.fluid;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCollisionHandler;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.State;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.stream.Stream;

public final class FluidState extends State<Fluid, FluidState> {
	public static Codec<FluidState> CODEC;
	public static int MAX_AMOUNT;
	public static int MAX_FLUID_LEVEL;
	public FluidState(Fluid fluid, Reference2ObjectArrayMap<Property<?>, Comparable<?>> propertyMap, MapCodec<FluidState> codec) { throw new UnsupportedOperationException(); }
	public Fluid getFluid() { throw new UnsupportedOperationException(); }
	public boolean isStill() { throw new UnsupportedOperationException(); }
	public boolean isEqualAndStill(Fluid fluid) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public float getHeight(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public float getHeight() { throw new UnsupportedOperationException(); }
	public int getLevel() { throw new UnsupportedOperationException(); }
	public boolean canFlowTo(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onScheduledTick(ServerWorld world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public boolean hasRandomTicks() { throw new UnsupportedOperationException(); }
	public void onRandomTick(ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public ParticleEffect getParticle() { throw new UnsupportedOperationException(); }
	public boolean isIn(TagKey<Fluid> tag) { throw new UnsupportedOperationException(); }
	public boolean isIn(RegistryEntryList<Fluid> fluids) { throw new UnsupportedOperationException(); }
	public boolean isOf(Fluid fluid) { throw new UnsupportedOperationException(); }
	public float getBlastResistance() { throw new UnsupportedOperationException(); }
	public boolean canBeReplacedWith(BlockView world, BlockPos pos, Fluid fluid, Direction direction) { throw new UnsupportedOperationException(); }
	public VoxelShape getShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public Box getCollisionBox(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public RegistryEntry<Fluid> getRegistryEntry() { throw new UnsupportedOperationException(); }
	public Stream<TagKey<Fluid>> streamTags() { throw new UnsupportedOperationException(); }
	public void onEntityCollision(World world, BlockPos pos, Entity entity, EntityCollisionHandler handler) { throw new UnsupportedOperationException(); }
	public FluidState() {}
}
