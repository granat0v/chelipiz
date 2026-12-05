package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class GuardianEntityRenderState extends LivingEntityRenderState {
	public float spikesExtension;
	public float tailAngle;
	public Vec3d cameraPosVec;
	public Vec3d rotationVec;
	public Vec3d lookAtPos;
	public Vec3d beamTargetPos;
	public float beamTicks;
	public float beamProgress;
}
