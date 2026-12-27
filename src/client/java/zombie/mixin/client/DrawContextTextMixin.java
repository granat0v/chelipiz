package zombie.mixin.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import zombie.client.util.NameProtectText;

/**
 * NameProtect on vanilla GUI text: tab list, screens, and the vanilla chat/scoreboard when the
 * custom HUD is off. Each overload of {@code drawText} has exactly one text argument of its own
 * type, so the transformers attach unambiguously.
 */
@Mixin(DrawContext.class)
public class DrawContextTextMixin {
    @ModifyVariable(
            method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0)
    private Text zombie$nameProtectText(Text text) {
        return NameProtectText.transform(text);
    }

    @ModifyVariable(
            method = "drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/OrderedText;IIIZ)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0)
    private OrderedText zombie$nameProtectOrdered(OrderedText text) {
        return NameProtectText.transform(text);
    }
}
