package net.minecraft.client.gui.screen.pack;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.resource.ResourcePackCompatibility;
import net.minecraft.resource.ResourcePackManager;
import net.minecraft.resource.ResourcePackProfile;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

public class ResourcePackOrganizer {
	private ResourcePackManager resourcePackManager;
	public List<ResourcePackProfile> enabledPacks;
	public List<ResourcePackProfile> disabledPacks;
	public Function<ResourcePackProfile, Identifier> iconIdSupplier;
	public Consumer<ResourcePackOrganizer.AbstractPack> updateCallback;
	private Consumer<ResourcePackManager> applier;
	public ResourcePackOrganizer(Consumer<ResourcePackOrganizer.AbstractPack> updateCallback, Function<ResourcePackProfile, Identifier> iconIdSupplier, ResourcePackManager resourcePackManager, Consumer<ResourcePackManager> applier) { throw new UnsupportedOperationException(); }
	public Stream<ResourcePackOrganizer.Pack> getDisabledPacks() { throw new UnsupportedOperationException(); }
	public Stream<ResourcePackOrganizer.Pack> getEnabledPacks() { throw new UnsupportedOperationException(); }
	void refreshEnabledProfiles() { throw new UnsupportedOperationException(); }
	public void apply() { throw new UnsupportedOperationException(); }
	public void refresh() { throw new UnsupportedOperationException(); }
	public abstract class AbstractPack implements ResourcePackOrganizer.Pack {
		private ResourcePackProfile profile;
		public AbstractPack(ResourcePackProfile profile) { throw new UnsupportedOperationException(); }
		protected abstract List<ResourcePackProfile> getCurrentList();
		protected abstract List<ResourcePackProfile> getOppositeList();
		public Identifier getIconId() { throw new UnsupportedOperationException(); }
		public ResourcePackCompatibility getCompatibility() { throw new UnsupportedOperationException(); }
		public String getName() { throw new UnsupportedOperationException(); }
		public Text getDisplayName() { throw new UnsupportedOperationException(); }
		public Text getDescription() { throw new UnsupportedOperationException(); }
		public ResourcePackSource getSource() { throw new UnsupportedOperationException(); }
		public boolean isPinned() { throw new UnsupportedOperationException(); }
		public boolean isAlwaysEnabled() { throw new UnsupportedOperationException(); }
		protected void toggle() { throw new UnsupportedOperationException(); }
		private void toggleHighContrastOption() { throw new UnsupportedOperationException(); }
		protected void move(int offset) { throw new UnsupportedOperationException(); }
		public boolean canMoveTowardStart() { throw new UnsupportedOperationException(); }
		public void moveTowardStart() { throw new UnsupportedOperationException(); }
		public boolean canMoveTowardEnd() { throw new UnsupportedOperationException(); }
		public void moveTowardEnd() { throw new UnsupportedOperationException(); }
		public AbstractPack() {}
	}
	class DisabledPack extends ResourcePackOrganizer.AbstractPack {
		public DisabledPack(ResourcePackProfile resourcePackProfile) { throw new UnsupportedOperationException(); }
		protected List<ResourcePackProfile> getCurrentList() { throw new UnsupportedOperationException(); }
		protected List<ResourcePackProfile> getOppositeList() { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
		public void enable() { throw new UnsupportedOperationException(); }
		public void disable() { throw new UnsupportedOperationException(); }
		public DisabledPack() {}
	}
	class EnabledPack extends ResourcePackOrganizer.AbstractPack {
		public EnabledPack(ResourcePackProfile resourcePackProfile) { throw new UnsupportedOperationException(); }
		protected List<ResourcePackProfile> getCurrentList() { throw new UnsupportedOperationException(); }
		protected List<ResourcePackProfile> getOppositeList() { throw new UnsupportedOperationException(); }
		public boolean isEnabled() { throw new UnsupportedOperationException(); }
		public void enable() { throw new UnsupportedOperationException(); }
		public void disable() { throw new UnsupportedOperationException(); }
		public EnabledPack() {}
	}
	public interface Pack {
		Identifier getIconId();
		ResourcePackCompatibility getCompatibility();
		String getName();
		Text getDisplayName();
		Text getDescription();
		ResourcePackSource getSource();
		default Text getDecoratedDescription() { throw new UnsupportedOperationException(); }
		boolean isPinned();
		boolean isAlwaysEnabled();
		void enable();
		void disable();
		void moveTowardStart();
		void moveTowardEnd();
		boolean isEnabled();
		default boolean canBeEnabled() { throw new UnsupportedOperationException(); }
		default boolean canBeDisabled() { throw new UnsupportedOperationException(); }
		boolean canMoveTowardStart();
		boolean canMoveTowardEnd();
	}
	public ResourcePackOrganizer() {}
}
