package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.mainmenu.MenuSkin;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.StyleSpriteSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * The menus in our font: measuring and drawing both look their glyphs up here, so centred and trimmed text stays
 * right. Outside a world only (see {@link MenuSkin#font}).
 */
@Mixin(TextRenderer.class)
public abstract class MenuSkinFontMixin {
    @ModifyVariable(method = "getGlyphs", at = @At("HEAD"), argsOnly = true, require = 0)
    private StyleSpriteSource aquamarine$font(StyleSpriteSource source) {
        return MenuSkin.font(source);
    }
}
