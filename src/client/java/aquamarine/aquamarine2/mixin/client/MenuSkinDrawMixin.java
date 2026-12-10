package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.ui.mainmenu.MenuSkin;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * In the menus we draw ({@link aquamarine.aquamarine2.client.ui.menu.MenuChrome}) the vanilla widget sprites and menu
 * textures are dropped; anywhere else they are swapped for ours (see {@link MenuSkin}).
 */
@Mixin(DrawContext.class)
public abstract class MenuSkinDrawMixin {
    @Inject(method = "drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIII)V",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$dropSprite(RenderPipeline pipeline, Identifier sprite, int x, int y, int w, int h, int color, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.dropsSprite(sprite)) {
            ci.cancel();
        }
    }

    @Inject(method = "drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIIII)V",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$dropSpriteRegion(RenderPipeline pipeline, Identifier sprite, int a, int b, int c, int d, int e, int f,
                                             int g, int h, int i, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.dropsSprite(sprite)) {
            ci.cancel();
        }
    }

    @Inject(method = "drawTexturedQuad(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIFFFFI)V",
            at = @At("HEAD"), cancellable = true, require = 0)
    private void aquamarine$dropTexture(RenderPipeline pipeline, Identifier texture, int x1, int x2, int y1, int y2,
                                        float u1, float u2, float v1, float v2, int color, CallbackInfo ci) {
        if (aquamarine.aquamarine2.client.ui.menu.MenuChrome.dropsTexture(texture)) {
            ci.cancel();
        }
    }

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
