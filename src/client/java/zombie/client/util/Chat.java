package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

/**
 * Отправка служебных сообщений в чат клиента.
 */
public final class Chat {

    private static final String PREFIX = "[Aqua] ";

    private Chat() {
    }

    public static void msg(String message) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.inGameHud == null) {
            return;
        }
        client.inGameHud.getChatHud().addMessage(Text.literal(PREFIX + message));
    }
}
