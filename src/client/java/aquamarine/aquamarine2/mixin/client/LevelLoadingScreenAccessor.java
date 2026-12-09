package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Progress of the world loading screen, for our loader. */
@Mixin(LevelLoadingScreen.class)
public interface LevelLoadingScreenAccessor {
    @Accessor("loadProgress")
    float aquamarine$getLoadProgress();
}
