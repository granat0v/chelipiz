package net.minecraft.item;

import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LodestoneTrackerComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class CompassItem extends Item {
	private static Text LODESTONE_COMPASS_NAME;
	public CompassItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean hasGlint(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void inventoryTick(ItemStack stack, ServerWorld world, Entity entity, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public Text getName(ItemStack stack) { throw new UnsupportedOperationException(); }
	public CompassItem() {}
}
