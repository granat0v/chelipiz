package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.Fullbright;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/** Fullbright: the lightmap reads a brightness far above the vanilla maximum. */
@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @Redirect(method = "update", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;"))
    private Object aquamarine$gamma(SimpleOption<?> option) {
        if (option == MinecraftClient.getInstance().options.getGamma()) {
            double gamma = Fullbright.gamma();
            if (!Double.isNaN(gamma)) {
                return gamma;
            }
        }
        return option.getValue();
    }
}
