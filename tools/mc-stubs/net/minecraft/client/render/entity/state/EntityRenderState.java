package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricRenderState;
import net.minecraft.entity.EntityType;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class EntityRenderState implements FabricRenderState {
	public static int NO_OUTLINE;
	public EntityType<?> entityType;
	public double x;
	public double y;
	public double z;
	public float age;
	public float width;
	public float height;
	public float standingEyeHeight;
	public double squaredDistanceToCamera;
	public boolean invisible;
	public boolean sneaking;
	public boolean onFire;
	public int light;
	public int outlineColor;
	public Vec3d positionOffset;
	public Text displayName;
	public Vec3d nameLabelPos;
	public List<EntityRenderState.LeashData> leashDatas;
	public float shadowRadius;
	public List<EntityRenderState.ShadowPiece> shadowPieces;
	public boolean hasOutline() { throw new UnsupportedOperationException(); }
	public void addCrashReportDetails(CrashReportSection crashReportSection) { throw new UnsupportedOperationException(); }
	public static class LeashData {
		public Vec3d offset;
		public Vec3d startPos;
		public Vec3d endPos;
		public int leashedEntityBlockLight;
		public int leashHolderBlockLight;
		public int leashedEntitySkyLight;
		public int leashHolderSkyLight;
		public boolean slack;
	}
	public record ShadowPiece(float relativeX, float relativeY, float relativeZ, VoxelShape shapeBelow, float alpha) {
	}
}
