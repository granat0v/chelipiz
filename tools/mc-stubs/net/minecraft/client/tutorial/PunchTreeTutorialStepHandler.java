package net.minecraft.client.tutorial;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.toast.TutorialToast;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;

public class PunchTreeTutorialStepHandler implements TutorialStepHandler {
	private static int DELAY;
	private static Text TITLE;
	private static Text DESCRIPTION;
	private TutorialManager manager;
	private TutorialToast toast;
	private int ticks;
	private int punches;
	public PunchTreeTutorialStepHandler(TutorialManager manager) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void destroy() { throw new UnsupportedOperationException(); }
	public void onBlockBreaking(ClientWorld client, BlockPos pos, BlockState state, float progress) { throw new UnsupportedOperationException(); }
	public void onSlotUpdate(ItemStack stack) { throw new UnsupportedOperationException(); }
	public PunchTreeTutorialStepHandler() {}
}
