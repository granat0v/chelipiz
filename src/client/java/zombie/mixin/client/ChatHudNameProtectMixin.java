package zombie.mixin.client;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import zombie.client.util.NameProtectText;

/**
 * NameProtect: the transform (fake nick + password mask) is applied when a message enters the
 * chat, so both the custom chat block and the vanilla chat show it.
 */
@Mixin(ChatHud.class)
public class ChatHudNameProtectMixin {
    @ModifyVariable(method = "addMessage", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private Text zombie$nameProtect(Text text) {
        return NameProtectText.transform(text);
    }
}
