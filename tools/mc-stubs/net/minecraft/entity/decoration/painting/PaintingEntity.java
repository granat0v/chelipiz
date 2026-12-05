package net.minecraft.entity.decoration.painting;

import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Variants;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.decoration.AbstractDecorationEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.PaintingVariantTags;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaintingEntity extends AbstractDecorationEntity {
	private static TrackedData<RegistryEntry<PaintingVariant>> VARIANT;
	public static float PIXEL_SIZE;
	private static double PAINTING_DEPTH_OFFSET;
	public PaintingEntity(EntityType<? extends PaintingEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	private void setVariant(RegistryEntry<PaintingVariant> variant) { throw new UnsupportedOperationException(); }
	public RegistryEntry<PaintingVariant> getVariant() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public static Optional<PaintingEntity> placePainting(World world, BlockPos pos, Direction facing) { throw new UnsupportedOperationException(); }
	private static int getVariantArea(RegistryEntry<PaintingVariant> variant) { throw new UnsupportedOperationException(); }
	public PaintingEntity(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public PaintingEntity(World world, BlockPos pos, Direction direction, RegistryEntry<PaintingVariant> variant) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected Box calculateBoundingBox(BlockPos pos, Direction side) { throw new UnsupportedOperationException(); }
	private double getOffset(int length) { throw new UnsupportedOperationException(); }
	public void onBreak(ServerWorld world, Entity breaker) { throw new UnsupportedOperationException(); }
	public void onPlace() { throw new UnsupportedOperationException(); }
	public void refreshPositionAndAngles(double x, double y, double z, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public Vec3d getSyncedPos() { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public PaintingEntity() {}
}
