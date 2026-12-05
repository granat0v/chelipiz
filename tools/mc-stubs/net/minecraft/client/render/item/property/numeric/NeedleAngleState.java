package net.minecraft.client.render.item.property.numeric;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.math.MathHelper;
import org.jspecify.annotations.Nullable;

public abstract class NeedleAngleState {
	private boolean wobble;
	public NeedleAngleState(boolean wobble) { throw new UnsupportedOperationException(); }
	public float getValue(ItemStack stack, ClientWorld world, HeldItemContext pos, int seed) { throw new UnsupportedOperationException(); }
	protected abstract float getAngle(ItemStack stack, ClientWorld world, int seed, HeldItemContext context);
	protected boolean hasWobble() { throw new UnsupportedOperationException(); }
	protected NeedleAngleState.Angler createAngler(float speedMultiplier) { throw new UnsupportedOperationException(); }
	public static NeedleAngleState.Angler createWobblyAngler(float speedMultiplier) { throw new UnsupportedOperationException(); }
	public static NeedleAngleState.Angler createInstantAngler() { throw new UnsupportedOperationException(); }
	public interface Angler {
		float getAngle();
		boolean shouldUpdate(long time);
		void update(long time, float target);
	}
	public NeedleAngleState() {}
}
