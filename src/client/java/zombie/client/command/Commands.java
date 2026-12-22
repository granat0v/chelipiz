package zombie.client.command;

import java.util.Locale;
import zombie.client.module.Module;
import zombie.client.module.Modules;
import zombie.client.module.impl.combat.PvpStats;
import zombie.client.module.impl.misc.Notifications;
import zombie.client.util.Chat;

/**
 * Чат-команды клиента (префикс '.').
 * Перехват сообщений выполняется в ClientPlayNetworkHandlerMixin.
 */
public final class Commands {

    private Commands() {
    }

    /**
     * @return true, если сообщение обработано как команда и не должно уходить на сервер.
     */
    public static boolean handle(String message) {
        if (message == null || !message.startsWith(".")) {
            return false;
        }
        String[] parts = message.trim().split("\\s+");
        String cmd = parts[0].toLowerCase(Locale.ROOT);
        switch (cmd) {
            case ".help" -> Chat.msg("Команды: .help, .modules, .toggle <модуль>, .stats");
            case ".modules" -> listModules();
            case ".toggle" -> toggle(parts);
            case ".stats" -> stats();
            default -> Chat.msg("Неизвестная команда: " + cmd + " (.help)");
        }
        return true;
    }

    private static void listModules() {
        StringBuilder sb = new StringBuilder("Модули: ");
        boolean first = true;
        for (Module module : Modules.get().all()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(module.getName()).append(module.isEnabled() ? " [on]" : " [off]");
            first = false;
        }
        Chat.msg(sb.toString());
    }

    private static void toggle(String[] parts) {
        if (parts.length < 2) {
            Chat.msg("Использование: .toggle <модуль>");
            return;
        }
        Module module = Modules.get().byName(parts[1]);
        if (module == null) {
            Chat.msg("Нет модуля: " + parts[1] + " (.modules)");
            return;
        }
        module.toggle();
        if (Notifications.active() && !(module instanceof Notifications)) {
            Chat.msg(module.getName() + (module.isEnabled() ? ": включён" : ": выключен"));
        }
    }

    private static void stats() {
        Module module = Modules.get().byName("PvpStats");
        if (!(module instanceof PvpStats stats)) {
            Chat.msg("Модуль PvpStats не найден");
            return;
        }
        Chat.msg(stats.summary());
    }
}
