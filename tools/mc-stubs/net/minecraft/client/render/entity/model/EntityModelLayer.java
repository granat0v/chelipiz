package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public record EntityModelLayer(Identifier id, String name) {
	public String toString() { throw new UnsupportedOperationException(); }
}
