package net.minecraft.entity.boss.dragon;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.item.ItemStack;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import org.jspecify.annotations.Nullable;

public class EnderDragonPart extends Entity {
	public EnderDragonEntity owner;
	public String name;
	private EntityDimensions partDimensions;
	public EnderDragonPart(EnderDragonEntity owner, String name, float width, float height) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public boolean isPartOf(Entity entity) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public EntityDimensions getDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public boolean shouldSave() { throw new UnsupportedOperationException(); }
	public EnderDragonPart() {}
}
