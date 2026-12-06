package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

/** Read access to the chat geometry, so HUD blocks can make room for the open chat. */
@Mixin(ChatHud.class)
public interface ChatHudAccessor {
    @Accessor("visibleMessages")
    List<?> aquamarine$visibleMessages();

    @Accessor("messages")
    List<net.minecraft.client.gui.hud.ChatHudLine> aquamarine$messages();

    @Accessor("scrolledLines")
    int aquamarine$scrolledLines();

    @Invoker("getWidth")
    int aquamarine$width();

    @Invoker("getChatScale")
    double aquamarine$scale();

    @Invoker("getLineHeight")
    int aquamarine$lineHeight();

    @Invoker("isChatHidden")
    boolean aquamarine$hidden();
}
