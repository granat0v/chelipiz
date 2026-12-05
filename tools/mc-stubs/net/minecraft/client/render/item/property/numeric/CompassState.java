package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LodestoneTrackerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public class CompassState extends NeedleAngleState {
	public static MapCodec<CompassState> CODEC;
	private NeedleAngleState.Angler aimedAngler;
	private NeedleAngleState.Angler aimlessAngler;
	private CompassState.Target target;
	private Random random;
	public CompassState(boolean wobble, CompassState.Target target) { throw new UnsupportedOperationException(); }
	protected float getAngle(ItemStack stack, ClientWorld world, int seed, HeldItemContext context) { throw new UnsupportedOperationException(); }
	private float getAimlessAngle(int seed, long time) { throw new UnsupportedOperationException(); }
	private float getAngleTo(HeldItemContext from, long time, BlockPos to) { throw new UnsupportedOperationException(); }
	private static boolean canPointTo(HeldItemContext from, GlobalPos to) { throw new UnsupportedOperationException(); }
	private static double getAngleTo(HeldItemContext from, BlockPos to) { throw new UnsupportedOperationException(); }
	private static float getBodyYaw(HeldItemContext context) { throw new UnsupportedOperationException(); }
	private static int scatter(int seed) { throw new UnsupportedOperationException(); }
	protected CompassState.Target getTarget() { throw new UnsupportedOperationException(); }
	public enum Target implements StringIdentifiable {
		NONE, LODESTONE, SPAWN, RECOVERY;
		Target() {}
		public static Codec<CompassState.Target> CODEC;
		private String name;
		Target(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		GlobalPos getPosition(ClientWorld world, ItemStack stack, HeldItemContext context) { throw new UnsupportedOperationException(); }
	}
	public CompassState() {}
}
