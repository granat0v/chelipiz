package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.InputUtil;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public record KeyInput(int key, int scancode, int modifiers) implements AbstractInput {
	public int getKeycode() { throw new UnsupportedOperationException(); }
	public @interface KeyAction {
	}
}
