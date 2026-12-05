package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class MovementTutorialStepHandler implements TutorialStepHandler {
	private static int MOVE_COMPLETION_TICKS;
	private static int LOOK_COMPLETION_TICKS;
	private static int TOAST_SHOW_DELAY_TICKS;
	private static int LOOK_TOAST_DELAY_TICKS;
	private static int COMPLETION_TICKS_UNSET;
	private static Text MOVE_TITLE;
	private static Text MOVE_DESCRIPTION;
	private static Text LOOK_TITLE;
	private static Text LOOK_DESCRIPTION;
	private TutorialManager manager;
	private TutorialToast moveToast;
	private TutorialToast lookAroundToast;
	private int ticks;
	private int movedTicks;
	private int lookedAroundTicks;
	private boolean movedLastTick;
	private boolean lookedAroundLastTick;
	private int moveAroundCompletionTicks;
	private int lookAroundCompletionTicks;
	public MovementTutorialStepHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void onMovement(Input input) { throw new UnsupportedOperationException(); }
	public void onMouseUpdate(double deltaX, double deltaY) { throw new UnsupportedOperationException(); }
	public MovementTutorialStepHandler() {}
}
