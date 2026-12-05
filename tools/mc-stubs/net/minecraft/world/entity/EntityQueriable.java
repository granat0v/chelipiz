package net.minecraft.world.entity;

import org.jspecify.annotations.Nullable;
import java.util.UUID;

public interface EntityQueriable<T> {
	T lookup(UUID uuid);
}
