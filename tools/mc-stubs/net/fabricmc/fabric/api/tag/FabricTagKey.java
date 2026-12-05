package net.fabricmc.fabric.api.tag;

import net.minecraft.registry.tag.TagKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public interface FabricTagKey {
	default String getTranslationKey() { throw new UnsupportedOperationException(); }
	default Text getName() { throw new UnsupportedOperationException(); }
}
