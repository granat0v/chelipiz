package net.minecraft.entity.effect;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.StringHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.List;

public final class StatusEffectUtil {
	public StatusEffectUtil() { throw new UnsupportedOperationException(); }
	public static Text getDurationText(StatusEffectInstance effect, float multiplier, float tickRate) { throw new UnsupportedOperationException(); }
	public static boolean hasHaste(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static int getHasteAmplifier(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean hasWaterBreathing(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static boolean canIncreaseAirOnLand(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public static List<ServerPlayerEntity> addEffectToPlayersWithinDistance(ServerWorld world, Entity entity, Vec3d origin, double range, StatusEffectInstance statusEffectInstance, int duration) { throw new UnsupportedOperationException(); }
}
