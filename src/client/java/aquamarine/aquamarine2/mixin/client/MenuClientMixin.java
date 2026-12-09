package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.ui.mainmenu.MainMenuScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Every vanilla title screen the game opens becomes ours (demo mode keeps the vanilla one). */
@Mixin(MinecraftClient.class)
public abstract class MenuClientMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen aquamarine$mainMenu(Screen screen) {
        if (screen != null && screen.getClass() == TitleScreen.class && MainMenu.menuOn()
                && !((MinecraftClient) (Object) this).isDemo()) {
            return new MainMenuScreen();
        }
        return screen;
    }
}
