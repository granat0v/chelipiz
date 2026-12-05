package net.minecraft.block.enums;

import net.minecraft.block.dispenser.ItemDispenserBehavior;
import net.minecraft.block.entity.VaultBlockEntity;
import net.minecraft.block.vault.VaultConfig;
import net.minecraft.block.vault.VaultServerData;
import net.minecraft.block.vault.VaultSharedData;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public enum VaultState implements StringIdentifiable {
	INACTIVE, ACTIVE, UNLOCKING, EJECTING;
	VaultState() {}
	private static int UNLOCKING_TO_EJECTING_DELAY;
	private static int EJECTING_ITEM_DELAY;
	private static int ACTIVE_STATE_UPDATE_DELAY;
	private static int INACTIVE_STATE_UPDATE_DELAY;
	private String id;
	private VaultState.Light light;
	VaultState(String id, VaultState.Light light) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public int getLuminance() { throw new UnsupportedOperationException(); }
	public VaultState update(ServerWorld world, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
	private static VaultState updateActiveState(ServerWorld world, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, double radius) { throw new UnsupportedOperationException(); }
	public void onStateChange(ServerWorld world, BlockPos pos, VaultState newState, VaultConfig config, VaultSharedData sharedData, boolean ominous) { throw new UnsupportedOperationException(); }
	protected void onChangedTo(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData, boolean ominous) { throw new UnsupportedOperationException(); }
	protected void onChangedFrom(ServerWorld world, BlockPos pos, VaultConfig config, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
	private void ejectItem(ServerWorld world, BlockPos pos, ItemStack stack, float pitchModifier) { throw new UnsupportedOperationException(); }
	enum Light {
		HALF_LIT, LIT;
		Light() {}
		public int luminance;
		Light(int luminance) { throw new UnsupportedOperationException(); }
	}
}
