package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class PowderSnowBucketItem extends BlockItem implements FluidModificationItem {
	private static int BLOCK_PLACE_FLAGS;
	private SoundEvent placeSound;
	public PowderSnowBucketItem(Block block, SoundEvent placeSound, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	protected SoundEvent getPlaceSound(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean placeFluid(LivingEntity user, World world, BlockPos pos, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public PowderSnowBucketItem() {}
}
