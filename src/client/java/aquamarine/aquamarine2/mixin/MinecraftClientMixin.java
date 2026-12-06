package aquamarine.aquamarine2.mixin;

import aquamarine.aquamarine2.Aquamarine2Client;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Polls the ClickGUI key once per client tick input pass. */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {

    @Inject(method = "handleInputEvents()V", at = @At("TAIL"))
    private void aquamarine$pollClickGui(CallbackInfo ci) {
        Aquamarine2Client client = Aquamarine2Client.get();
        if (client == null || !client.ready) return;
        client.handleKeyPoll();

        // custom rebind (kept in config) polled directly
        MinecraftClient mc = MinecraftClient.getInstance();
        int key = client.config().clickGuiKey;
        if (key > 0 && mc.currentScreen == null
                && InputUtil.isKeyPressed(mc.getWindow(), key)) {
            System.out.println("[aquamarine2] opening ClickGui (direct key " + key + ")");
            mc.setScreen(new aquamarine.aquamarine2.gui.ClickGuiScreen());
        }
    }
}
