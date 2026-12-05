package net.minecraft.entity;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.SpawnHelper;
import net.minecraft.world.WorldView;
import org.jspecify.annotations.Nullable;

public interface SpawnLocationTypes {
	public static final SpawnLocation UNRESTRICTED = null;
	public static final SpawnLocation IN_WATER = null;
	public static final SpawnLocation IN_LAVA = null;
	public static final SpawnLocation ON_GROUND = null;
}
