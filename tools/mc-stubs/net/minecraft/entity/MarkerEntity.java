package net.minecraft.entity;

import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;

public class MarkerEntity extends Entity {
	public MarkerEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected boolean couldAcceptPassenger() { throw new UnsupportedOperationException(); }
	protected void addPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public MarkerEntity() {}
}
