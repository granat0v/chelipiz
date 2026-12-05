package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
    @Accessor("itemUseCooldown")
    int aquamarine$getItemUseCooldown();

    @Accessor("itemUseCooldown")
    void aquamarine$setItemUseCooldown(int cooldown);
}
