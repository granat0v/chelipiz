package zombie.client.mixin.client;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.command.Commands;

/**
 * Перехватывает исходящий чат для чат-команд клиента (префикс '.').
 */
@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerMixin {

    @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true)
    private void aqua$handleCommand(String message, CallbackInfo ci) {
        if (Commands.handle(message)) {
            ci.cancel();
        }
    }
}
