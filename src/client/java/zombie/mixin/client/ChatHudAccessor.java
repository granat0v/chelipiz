package zombie.mixin.client;

import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.List;

/** Read access to the chat geometry, so HUD blocks can make room for the open chat. */
@Mixin(ChatHud.class)
public interface ChatHudAccessor {
    @Accessor("visibleMessages")
    List<?> zombie$visibleMessages();

    @Accessor("messages")
    List<net.minecraft.client.gui.hud.ChatHudLine> zombie$messages();

    @Accessor("scrolledLines")
    int zombie$scrolledLines();

    @Invoker("getWidth")
    int zombie$width();

    @Invoker("getChatScale")
    double zombie$scale();

    @Invoker("getLineHeight")
    int zombie$lineHeight();

    @Invoker("isChatHidden")
    boolean zombie$hidden();
}
