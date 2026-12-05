package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import java.util.Optional;

public record EntityFlagsPredicate(Optional<Boolean> isOnGround, Optional<Boolean> isOnFire, Optional<Boolean> isSneaking, Optional<Boolean> isSprinting, Optional<Boolean> isSwimming, Optional<Boolean> isFlying, Optional<Boolean> isBaby, Optional<Boolean> isInWater, Optional<Boolean> isFallFlying) {
	public static Codec<EntityFlagsPredicate> CODEC;
	public boolean test(Entity entity) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Optional<Boolean> isOnGround;
		private Optional<Boolean> isOnFire;
		private Optional<Boolean> isSneaking;
		private Optional<Boolean> isSprinting;
		private Optional<Boolean> isSwimming;
		private Optional<Boolean> isFlying;
		private Optional<Boolean> isBaby;
		private Optional<Boolean> isInWater;
		private Optional<Boolean> isFallFlying;
		public static EntityFlagsPredicate.Builder create() { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder onGround(Boolean onGround) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder onFire(Boolean onFire) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder sneaking(Boolean sneaking) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder sprinting(Boolean sprinting) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder swimming(Boolean swimming) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder flying(Boolean flying) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder isBaby(Boolean baby) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder isInWater(Boolean inWater) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate.Builder isFallFlying(Boolean fallFlying) { throw new UnsupportedOperationException(); }
		public EntityFlagsPredicate build() { throw new UnsupportedOperationException(); }
	}
}
