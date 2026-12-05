package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.function.Function;

public enum TutorialStep {
	MOVEMENT, FIND_TREE, PUNCH_TREE, OPEN_INVENTORY, CRAFT_PLANKS, NONE;
	TutorialStep() {}
	private String name;
	private Function<TutorialManager, ? extends TutorialStepHandler> handlerFactory;
	<T extends TutorialStepHandler>TutorialStep(String name, Function<TutorialManager, T> factory) { throw new UnsupportedOperationException(); }
	public TutorialStepHandler createHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public static TutorialStep byName(String name) { throw new UnsupportedOperationException(); }
}
