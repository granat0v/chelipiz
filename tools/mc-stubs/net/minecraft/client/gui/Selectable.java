package net.minecraft.client.gui;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.navigation.Navigable;
import java.util.Collection;
import java.util.List;

public interface Selectable extends Navigable, Narratable {
	Selectable.SelectionType getType();
	default boolean isInteractable() { throw new UnsupportedOperationException(); }
	default Collection<? extends Selectable> getNarratedParts() { throw new UnsupportedOperationException(); }
	public enum SelectionType {
		NONE, HOVERED, FOCUSED;
		public boolean isFocused() { throw new UnsupportedOperationException(); }
	}
}
