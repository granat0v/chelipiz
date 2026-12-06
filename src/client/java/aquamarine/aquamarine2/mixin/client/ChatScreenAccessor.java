package aquamarine.aquamarine2.mixin.client;

import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/** Lets the Aquamarine chat run the click actions of its own lines, as the vanilla chat does. */
@Mixin(ChatScreen.class)
public interface ChatScreenAccessor {
    @Invoker("handleClickEvent")
    boolean aquamarine$handleClick(Style style, boolean insert);

    @Accessor("chatField")
    TextFieldWidget aquamarine$field();
}
