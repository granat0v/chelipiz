package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.mainmenu.MenuSkin;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Swaps the sprites and textures of the vanilla widgets for ours (see {@link MenuSkin}). */
@Mixin(DrawContext.class)
public abstract class MenuSkinDrawMixin {
    @ModifyVariable(method = "drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIII)V",
            at = @At("HEAD"), argsOnly = true, require = 0)
    private Identifier aquamarine$sprite(Identifier sprite) {
        return MenuSkin.sprite(sprite);
    }

    @ModifyVariable(method = "drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIIII)V",
            at = @At("HEAD"), argsOnly = true, require = 0)
    private Identifier aquamarine$spriteRegion(Identifier sprite) {
        return MenuSkin.sprite(sprite);
    }

    @ModifyVariable(method = "drawTexturedQuad(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIFFFFI)V",
            at = @At("HEAD"), argsOnly = true, require = 0)
    private Identifier aquamarine$texture(Identifier texture) {
        return MenuSkin.texture(texture);
    }
}
