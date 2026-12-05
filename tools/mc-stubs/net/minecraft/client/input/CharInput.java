package net.minecraft.client.input;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.StringHelper;

public record CharInput(int codepoint, int modifiers) {
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean isValidChar() { throw new UnsupportedOperationException(); }
}
