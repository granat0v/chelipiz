package net.minecraft.entity.conversion;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.scoreboard.Team;
import org.jspecify.annotations.Nullable;

public record EntityConversionContext(EntityConversionType type, boolean keepEquipment, boolean preserveCanPickUpLoot, Team team) {
	public static EntityConversionContext create(MobEntity entity, boolean keepEquipment, boolean preserveCanPickUpLoot) { throw new UnsupportedOperationException(); }
	public interface Finalizer<T> {
		void finalizeConversion(T convertedEntity);
	}
}
