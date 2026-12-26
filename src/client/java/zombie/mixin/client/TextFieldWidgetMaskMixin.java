package zombie.mixin.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import zombie.client.util.NameProtectText;

/**
 * "Скрывать пароль": the password part of /reg, /login and friends is drawn as asterisks in the
 * input field. The mask keeps the text length, so the caret and cursor math stay correct, and
 * the real command still goes to the server untouched.
 */
@Mixin(TextFieldWidget.class)
public class TextFieldWidgetMaskMixin {
    @Shadow
    private String text;

    @Unique
    private String zombie$realText;

    @Inject(method = "renderWidget", at = @At("HEAD"))
    private void zombie$maskPassword(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        zombie$realText = text;
        String masked = NameProtectText.maskInput(text);
        if (!masked.equals(text)) {
            text = masked;
        }
    }

    @Inject(method = "renderWidget", at = @At("RETURN"))
    private void zombie$unmaskPassword(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        if (zombie$realText != null) {
            text = zombie$realText;
            zombie$realText = null;
        }
    }
}
