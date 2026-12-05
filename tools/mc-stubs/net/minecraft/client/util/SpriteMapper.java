package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;

public record SpriteMapper(Identifier sheet, String prefix) {
	public SpriteIdentifier map(Identifier id) { throw new UnsupportedOperationException(); }
	public SpriteIdentifier mapVanilla(String id) { throw new UnsupportedOperationException(); }
}
