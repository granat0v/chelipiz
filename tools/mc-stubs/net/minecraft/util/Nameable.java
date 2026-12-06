package net.minecraft.util;

import net.minecraft.text.Text;
public interface Nameable {
	Text getName();
	default String getStringifiedName() { throw new UnsupportedOperationException(); }
	default boolean hasCustomName() { throw new UnsupportedOperationException(); }
	default Text getDisplayName() { throw new UnsupportedOperationException(); }
	default Text getCustomName() { throw new UnsupportedOperationException(); }
}
