package net.minecraft.item;

import com.google.common.collect.Maps;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import java.util.Map;

public class DyeItem extends Item implements SignChangingItem {
	private static Map<DyeColor, DyeItem> DYES;
	private DyeColor color;
	public DyeItem(DyeColor color, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public DyeColor getColor() { throw new UnsupportedOperationException(); }
	public static DyeItem byColor(DyeColor color) { throw new UnsupportedOperationException(); }
	public boolean useOnSign(World world, SignBlockEntity signBlockEntity, boolean front, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public DyeItem() {}
}
