package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public record MouseInput(int button, int modifiers) implements AbstractInput {
	public int getKeycode() { throw new UnsupportedOperationException(); }
	public @interface ButtonCode {
	}
	public @interface MouseAction {
	}
}
