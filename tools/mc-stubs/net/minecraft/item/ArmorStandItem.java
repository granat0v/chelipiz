package net.minecraft.item;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.function.Consumer;

public class ArmorStandItem extends Item {
	private static float YAW_STEP_DEGREES;
	private static float YAW_HALF_STEP_DEGREES;
	private static float PLACE_SOUND_VOLUME;
	private static float PLACE_SOUND_PITCH;
	public ArmorStandItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public ArmorStandItem() {}
}
