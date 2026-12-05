package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.input.AbstractInput;
import net.minecraft.client.input.MouseInput;

public record Click(double x, double y, MouseInput buttonInfo) implements AbstractInput {
	public int getKeycode() { throw new UnsupportedOperationException(); }
	public int button() { throw new UnsupportedOperationException(); }
	public int modifiers() { throw new UnsupportedOperationException(); }
}
