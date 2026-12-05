package net.minecraft.entity.vehicle;

import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.world.World;
import java.util.function.Supplier;

public class BoatEntity extends AbstractBoatEntity {
	public BoatEntity(EntityType<? extends BoatEntity> entityType, World world, Supplier<Item> supplier) { throw new UnsupportedOperationException(); }
	protected double getPassengerAttachmentY(EntityDimensions dimensions) { throw new UnsupportedOperationException(); }
	public BoatEntity() {}
}
