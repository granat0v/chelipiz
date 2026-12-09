package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Status line of the connecting screen, for our loader. */
@Mixin(ConnectScreen.class)
public interface ConnectScreenAccessor {
    @Accessor("status")
    Text aquamarine$getStatus();
}
