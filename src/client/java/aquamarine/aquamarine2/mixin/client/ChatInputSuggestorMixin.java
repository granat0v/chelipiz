package aquamarine.aquamarine2.mixin.client;

import aquamarine.aquamarine2.client.command.CommandManager;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.suggestion.Suggestions;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Suggestions for our commands in the vanilla list: while the chat line starts with our prefix, the suggestor asks
 * the {@link CommandManager} instead of the server's command tree, and shows the usage of the command in grey.
 */
@Mixin(ChatInputSuggestor.class)
public abstract class ChatInputSuggestorMixin {
    @Shadow @Final MinecraftClient client;
    @Shadow @Final private Screen owner;
    @Shadow @Final TextFieldWidget textField;
    @Shadow @Final TextRenderer textRenderer;
    @Shadow @Final private List<OrderedText> messages;
    @Shadow private int x;
    @Shadow private int width;
    @Shadow private ParseResults<?> parse;
    @Shadow private CompletableFuture<Suggestions> pendingSuggestions;
    @Shadow private ChatInputSuggestor.SuggestionWindow window;
    @Shadow private boolean windowActive;
    @Shadow boolean completingSuggestions;

    @Shadow
    public abstract void show(boolean narrateFirstSuggestion);

    @Inject(method = "refresh", at = @At("HEAD"), cancellable = true)
    private void aquamarine$commands(CallbackInfo ci) {
        if (!(owner instanceof ChatScreen)) {
            return;
        }
        String text = textField.getText();
        if (!CommandManager.owns(text)) {
            return;
        }
        ci.cancel();
        parse = null;
        if (!completingSuggestions) {
            textField.setSuggestion(null);
            window = null;
        }
        messages.clear();
        int cursor = textField.getCursor();
        if (window == null || !completingSuggestions) {
            pendingSuggestions = CompletableFuture.completedFuture(CommandManager.suggest(text, cursor));
            Suggestions s = pendingSuggestions.join();
            if (s.isEmpty() && cursor == text.length()) {
                String hint = CommandManager.hint(text);
                if (hint != null) {
                    messages.add(OrderedText.styledForwardsVisitedString(hint, Style.EMPTY.withColor(Formatting.GRAY)));
                    x = textField.getCharacterX(0);
                    width = textRenderer.getWidth(hint);
                }
            }
            if (windowActive && client.options.getAutoSuggestions().getValue()) {
                show(false);
            }
        }
    }
}
