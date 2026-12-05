package net.minecraft.entity.damage;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record FallLocation(String id) {
	public static FallLocation GENERIC;
	public static FallLocation LADDER;
	public static FallLocation VINES;
	public static FallLocation WEEPING_VINES;
	public static FallLocation TWISTING_VINES;
	public static FallLocation SCAFFOLDING;
	public static FallLocation OTHER_CLIMBABLE;
	public static FallLocation WATER;
	public static FallLocation fromBlockState(BlockState state) { throw new UnsupportedOperationException(); }
	public static FallLocation fromEntity(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public String getDeathMessageKey() { throw new UnsupportedOperationException(); }
}
