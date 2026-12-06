package net.minecraft.world.entity;
import java.util.UUID;

public interface EntityQueriable<T> {
	T lookup(UUID uuid);
}
