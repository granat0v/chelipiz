package zombie.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import zombie.client.ui.pvz.PvzGameMenuScreen;
import zombie.client.ui.pvz.PvzMultiplayerScreen;
import zombie.client.ui.pvz.PvzSelectWorldScreen;
import zombie.client.ui.pvz.PvzTitleScreen;

/**
 * Sets the dynamic window title ({@code Zombie Client 1.21.11 - <server IP / Одиночный мир>}) and redirects vanilla
 * main menus to the Plants vs. Zombies themed screens.
 */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientTitleMixin {
    @Shadow
    public Screen currentScreen;

    @Shadow
    public abstract boolean isInSingleplayer();

    @Shadow
    public abstract ServerInfo getCurrentServerEntry();

    @Shadow
    public abstract void updateWindowTitle();

    @Unique
    private String zombie$lastTitle = "";

    @Inject(method = "getWindowTitle", at = @At("HEAD"), cancellable = true)
    private void zombie$windowTitle(CallbackInfoReturnable<String> cir) {
        String base = "Zombie Client 1.21.11";
        MinecraftClient self = (MinecraftClient) (Object) this;
        if (self.world != null) {
            if (isInSingleplayer()) {
                cir.setReturnValue(base + " - Одиночный мир");
                return;
            }
            ServerInfo entry = getCurrentServerEntry();
            if (entry != null && entry.address != null && !entry.address.isEmpty()) {
                cir.setReturnValue(base + " - " + entry.address);
                return;
            }
            cir.setReturnValue(base + " - Сетевая игра");
            return;
        }
        cir.setReturnValue(base);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void zombie$syncWindowTitle(CallbackInfo ci) {
        MinecraftClient self = (MinecraftClient) (Object) this;
        String now = self.getWindowTitle();
        if (!now.equals(zombie$lastTitle)) {
            zombie$lastTitle = now;
            updateWindowTitle();
        }
    }

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen zombie$redirectMenus(Screen screen) {
        if (screen == null) {
            return null;
        }
        Class<?> cls = screen.getClass();
        if (cls == TitleScreen.class) {
            return new PvzTitleScreen();
        }
        if (cls == SelectWorldScreen.class) {
            Screen back = (currentScreen != null && currentScreen.getClass() != SelectWorldScreen.class)
                    ? currentScreen : new PvzTitleScreen();
            return new PvzSelectWorldScreen(back);
        }
        if (cls == MultiplayerScreen.class) {
            Screen back = (currentScreen != null && currentScreen.getClass() != MultiplayerScreen.class)
                    ? currentScreen : new PvzTitleScreen();
            return new PvzMultiplayerScreen(back);
        }
        if (cls == GameMenuScreen.class) {
            return new PvzGameMenuScreen();
        }
        return screen;
    }
}
