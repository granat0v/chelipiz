package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Oxidizable;
import net.minecraft.entity.AnimationState;
import net.minecraft.entity.passive.CopperGolemState;
import java.util.Optional;

public class CopperGolemEntityRenderState extends ArmedEntityRenderState {
	public Oxidizable.OxidationLevel oxidationLevel;
	public CopperGolemState copperGolemState;
	public AnimationState spinHeadAnimationState;
	public AnimationState gettingItemAnimationState;
	public AnimationState gettingNoItemAnimationState;
	public AnimationState droppingItemAnimationState;
	public AnimationState droppingNoItemAnimationState;
	public Optional<BlockState> headBlockItemStack;
}
