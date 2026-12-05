package net.minecraft.entity.spawn;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.predicate.NumberRange;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.MoonPhase;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.dimension.DimensionType;

public record MoonBrightnessSpawnCondition(NumberRange.DoubleRange range) implements SpawnCondition {
	public static MapCodec<MoonBrightnessSpawnCondition> CODEC;
	public boolean test(SpawnContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<MoonBrightnessSpawnCondition> getCodec() { throw new UnsupportedOperationException(); }
}
