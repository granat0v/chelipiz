package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Sets the dynamic window title ({@code Zombie Client 1.21.11 - <server IP / Одиночный мир>}).
 */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientTitleMixin {
    @Shadow
    public abstract boolean isInSingleplayer();

    @Shadow
    public abstract ServerInfo getCurrentServerEntry();

    @Shadow
    public abstract void updateWindowTitle();

    @Unique
    private String zombie$lastTitle = "";

    @Unique
    private String zombie$buildTitle() {
        String base = "Zombie Client 1.21.11";
        MinecraftClient self = (MinecraftClient) (Object) this;
        if (self.world != null) {
            if (isInSingleplayer()) {
                return base + " - Одиночный мир";
            }
            ServerInfo entry = getCurrentServerEntry();
            if (entry != null && entry.address != null && !entry.address.isEmpty()) {
                return base + " - " + entry.address;
            }
            return base + " - Сетевая игра";
        }
        return base;
    }

    @Inject(method = "getWindowTitle", at = @At("HEAD"), cancellable = true)
    private void zombie$windowTitle(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(zombie$buildTitle());
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void zombie$syncWindowTitle(CallbackInfo ci) {
        String now = zombie$buildTitle();
        if (!now.equals(zombie$lastTitle)) {
            zombie$lastTitle = now;
            updateWindowTitle();
        }
    }
}
