package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class CraftPlanksTutorialStepHandler implements TutorialStepHandler {
	private static int DELAY;
	private static Text TITLE;
	private static Text DESCRIPTION;
	private TutorialManager manager;
	private TutorialToast toast;
	private int ticks;
	public CraftPlanksTutorialStepHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ItemStack stack) { throw new UnsupportedOperationException(); }
	public static boolean hasCrafted(ClientPlayerEntity player, TagKey<Item> tag) { throw new UnsupportedOperationException(); }
	public CraftPlanksTutorialStepHandler() {}
}
