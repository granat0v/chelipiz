package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.boss.dragon.EnderDragonFrameTracker;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public class EnderDragonEntityRenderState extends EntityRenderState {
	public float wingPosition;
	public float ticksSinceDeath;
	public boolean hurt;
	public Vec3d crystalBeamPos;
	public boolean inLandingOrTakeoffPhase;
	public boolean sittingOrHovering;
	public double squaredDistanceFromOrigin;
	public float tickProgress;
	public EnderDragonFrameTracker frameTracker;
	public EnderDragonFrameTracker.Frame getLerpedFrame(int age) { throw new UnsupportedOperationException(); }
	public float getNeckPartPitchOffset(int id, EnderDragonFrameTracker.Frame bodyFrame, EnderDragonFrameTracker.Frame neckFrame) { throw new UnsupportedOperationException(); }
}
