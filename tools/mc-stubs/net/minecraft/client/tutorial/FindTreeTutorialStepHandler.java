package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.jspecify.annotations.Nullable;

public class FindTreeTutorialStepHandler implements TutorialStepHandler {
	private static int DELAY;
	private static Text TITLE;
	private static Text DESCRIPTION;
	private TutorialManager manager;
	private TutorialToast toast;
	private int ticks;
	public FindTreeTutorialStepHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void onTarget(ClientWorld world, HitResult hitResult) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static boolean hasItem(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	public static boolean hasBrokenTreeBlocks(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	public FindTreeTutorialStepHandler() {}
}
