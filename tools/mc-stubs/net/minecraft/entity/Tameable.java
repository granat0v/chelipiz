package net.minecraft.entity;

import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Set;

public interface Tameable {
	LazyEntityReference<LivingEntity> getOwnerReference();
	World getEntityWorld();
	default LivingEntity getOwner() { throw new UnsupportedOperationException(); }
	default LivingEntity getTopLevelOwner() { throw new UnsupportedOperationException(); }
}
