package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BubbleColumnBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.ClientPlayerTickable;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class BubbleColumnSoundPlayer implements ClientPlayerTickable {
	private ClientPlayerEntity player;
	private boolean hasPlayedForCurrentColumn;
	private boolean firstTick;
	public BubbleColumnSoundPlayer(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public BubbleColumnSoundPlayer() {}
}
