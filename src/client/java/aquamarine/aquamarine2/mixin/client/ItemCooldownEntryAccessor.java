package aquamarine.aquamarine2.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Start and end tick of one running cooldown (the entry type is private to the game). */
@Mixin(targets = "net.minecraft.entity.player.ItemCooldownManager$Entry")
public interface ItemCooldownEntryAccessor {
    @Accessor("startTick")
    int aquamarine$start();

    @Accessor("endTick")
    int aquamarine$end();
}
