package aquamarine.aquamarine2.client.social;

import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Client-side chat commands, starting with a dot: they never reach the server.
 *
 * <pre>
 * .friends                 list
 * .friends add &lt;name&gt;      also: .friend, .f, .fr; a / + / добавить
 * .friends remove &lt;name&gt;   r / del / - / удалить
 * .friends toggle &lt;name&gt;   t
 * .friends list            l / ls / список
 * .friends clear           очистить
 * .friends online          who of the friends is on this server
 * </pre>
 */
public final class ChatCommands {
    public static final String PREFIX = ".";

    private ChatCommands() {
    }

    /** Returns true when the message was a client command (and must not be sent). */
    public static boolean handle(String message) {
        if (!message.startsWith(PREFIX) || message.length() < 2 || message.startsWith("..")) {
            return false;
        }
        String[] parts = message.substring(PREFIX.length()).trim().split("\\s+");
        String cmd = parts[0].toLowerCase(Locale.ROOT);
        switch (cmd) {
            case "friends", "friend", "f", "fr", "друзья", "друг" -> friends(parts);
            case "help", "помощь", "h" -> help();
            default -> {
                return false;
            }
        }
        return true;
    }

    private static void friends(String[] parts) {
        if (parts.length == 1) {
            list();
            return;
        }
        String sub = parts[1].toLowerCase(Locale.ROOT);
        String name = parts.length > 2 ? parts[2] : null;
        switch (sub) {
            case "add", "a", "+", "добавить" -> {
                if (name == null) {
                    usage("add <ник>");
                    return;
                }
                for (int i = 2; i < parts.length; i++) {
                    add(parts[i]);
                }
            }
            case "remove", "rem", "r", "del", "delete", "-", "удалить" -> {
                if (name == null) {
                    usage("remove <ник>");
                    return;
                }
                for (int i = 2; i < parts.length; i++) {
                    String n = parts[i];
                    if (FriendList.remove(n)) {
                        say(Text.literal("Удалён из друзей: ").append(name(n)));
                    } else {
                        error(n + " не в друзьях");
                    }
                }
            }
            case "toggle", "t" -> {
                if (name == null) {
                    usage("toggle <ник>");
                    return;
                }
                if (FriendList.is(name)) {
                    FriendList.remove(name);
                    say(Text.literal("Удалён из друзей: ").append(name(name)));
                } else {
                    add(name);
                }
            }
            case "list", "l", "ls", "список" -> list();
            case "clear", "очистить" -> {
                int n = FriendList.clear();
                say(Text.literal("Список друзей очищен (" + n + ")"));
            }
            case "online", "o", "онлайн" -> online();
            default -> {
                // ".friends Name" toggles, the shortest form
                if (FriendList.valid(parts[1])) {
                    if (FriendList.is(parts[1])) {
                        FriendList.remove(parts[1]);
                        say(Text.literal("Удалён из друзей: ").append(name(parts[1])));
                    } else {
                        add(parts[1]);
                    }
                } else {
                    usage("add | remove | toggle | list | online | clear");
                }
            }
        }
    }

    private static void add(String n) {
        if (!FriendList.valid(n)) {
            error("Неверный ник: " + n);
        } else if (FriendList.add(n)) {
            say(Text.literal("Добавлен в друзья: ").append(name(n)));
        } else {
            error(n + " уже в друзьях");
        }
    }

    private static void list() {
        List<String> all = FriendList.all();
        if (all.isEmpty()) {
            say(Text.literal("Друзей пока нет. ").append(dim(".friends add <ник> или СКМ по игроку")));
            return;
        }
        MutableText line = Text.literal("Друзья (" + all.size() + "): ");
        for (int i = 0; i < all.size(); i++) {
            if (i > 0) {
                line.append(dim(", "));
            }
            line.append(name(all.get(i)));
        }
        say(line);
    }

    private static void online() {
        MinecraftClient mc = MinecraftClient.getInstance();
        List<String> here = new ArrayList<>();
        if (mc.getNetworkHandler() != null) {
            for (PlayerListEntry e : mc.getNetworkHandler().getPlayerList()) {
                if (FriendList.is(e.getProfile().name())) {
                    here.add(e.getProfile().name());
                }
            }
        }
        if (here.isEmpty()) {
            say(Text.literal("Никого из друзей нет на сервере"));
            return;
        }
        MutableText line = Text.literal("На сервере (" + here.size() + "): ");
        for (int i = 0; i < here.size(); i++) {
            if (i > 0) {
                line.append(dim(", "));
            }
            line.append(name(here.get(i)));
        }
        say(line);
    }

    private static void help() {
        say(Text.literal("Команды: ").append(dim(".friends [add|remove|toggle|list|online|clear] <ник>")));
    }

    private static void usage(String args) {
        error("Использование: .friends " + args);
    }

    // ------------------------------------------------------------------ output

    private static MutableText name(String n) {
        int c = aquamarine.aquamarine2.client.module.impl.Friends.colour() & 0xFFFFFF;
        return Text.literal(n).styled(s -> s.withColor(c));
    }

    private static MutableText dim(String s) {
        return Text.literal(s).formatted(Formatting.GRAY);
    }

    private static void error(String s) {
        say(Text.literal(s).styled(st -> st.withColor(0xFF6B7A)));
    }

    private static void say(Text body) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int accent = Theme.accent & 0xFFFFFF;
        MutableText line = Text.literal("aquamarine ").styled(s -> s.withColor(accent).withBold(true))
                .append(Text.literal("» ").formatted(Formatting.DARK_GRAY).styled(s -> s.withBold(false)))
                .append(body.copy().styled(s -> s.withBold(false)));
        mc.inGameHud.getChatHud().addMessage(line);
    }
}
