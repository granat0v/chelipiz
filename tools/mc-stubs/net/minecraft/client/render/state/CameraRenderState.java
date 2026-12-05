package net.minecraft.client.render.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class CameraRenderState implements FabricRenderState {
	public BlockPos blockPos;
	public Vec3d pos;
	public boolean initialized;
	public Vec3d entityPos;
	public Quaternionf orientation;
}
