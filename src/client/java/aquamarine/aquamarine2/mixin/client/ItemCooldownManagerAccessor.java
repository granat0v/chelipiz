package aquamarine.aquamarine2.mixin.client;

import net.minecraft.entity.player.ItemCooldownManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

/** Read access to the running item cooldowns, for the cooldowns block. */
@Mixin(ItemCooldownManager.class)
public interface ItemCooldownManagerAccessor {
    @Accessor("entries")
    Map<net.minecraft.util.Identifier, ?> aquamarine$entries();

    @Accessor("tick")
    int aquamarine$tick();
}
