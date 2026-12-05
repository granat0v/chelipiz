package net.minecraft.block.dispenser;

import com.mojang.logging.LogUtils;
import net.minecraft.block.*;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SkullBlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.passive.AbstractDonkeyEntity;
import net.minecraft.entity.passive.ArmadilloEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.potion.Potions;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.DyeColor;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public interface DispenserBehavior {
	public static final Logger LOGGER = null;
	public static final int BRUSH_SCUTE_DAMAGE = 0;
	public static final int MUD_PARTICLE_COUNT = 0;
	public static final int WAX_ON_WORLD_EVENT = 0;
	public static final DispenserBehavior NOOP = null;
	ItemStack dispense(BlockPointer pointer, ItemStack stack);
	static void registerDefaults() { throw new UnsupportedOperationException(); }
}
