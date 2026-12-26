package zombie.mixin.client.fx;

import zombie.client.module.impl.render.FuckTrash;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** FuckTrash sound mixer: every sound's own volume is scaled by the fader of its group; muted groups never start. */
@Mixin(SoundSystem.class)
public abstract class FxFuckTrashSoundMixin {
    @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)Lnet/minecraft/client/sound/SoundSystem$PlayResult;",
            at = @At("HEAD"), cancellable = true)
    private void zombie$mute(SoundInstance sound, CallbackInfoReturnable<SoundSystem.PlayResult> cir) {
        if (FuckTrash.active() != null && FuckTrash.volume(sound.getId(), 1f) <= 0f) {
            cir.setReturnValue(SoundSystem.PlayResult.NOT_STARTED);
        }
    }

    @ModifyExpressionValue(method = "play(Lnet/minecraft/client/sound/SoundInstance;)Lnet/minecraft/client/sound/SoundSystem$PlayResult;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/sound/SoundInstance;getVolume()F"))
    private float zombie$scale(float volume, SoundInstance sound) {
        return volume * FuckTrash.volume(sound.getId(), volume);
    }

    /** Looping / moving sounds re-read their volume every tick. */
    @ModifyExpressionValue(method = "getAdjustedVolume(Lnet/minecraft/client/sound/SoundInstance;)F",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/sound/SoundInstance;getVolume()F"))
    private float zombie$scaleTick(float volume, SoundInstance sound) {
        return volume * FuckTrash.volume(sound.getId(), -1f);
    }
}
