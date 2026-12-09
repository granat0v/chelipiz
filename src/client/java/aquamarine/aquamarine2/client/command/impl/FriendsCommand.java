package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.module.impl.Friends;
import aquamarine.aquamarine2.client.social.FriendList;
import net.minecraft.text.MutableText;

import java.util.ArrayList;
import java.util.List;

/** {@code .friends add|remove|toggle|list|online|clear}, and {@code .friends <name>} toggles. */
public final class FriendsCommand extends Command {
    private static final List<String> SUBS = List.of("add", "remove", "toggle", "list", "online", "clear");

    public FriendsCommand() {
        super("friends", "Список друзей", "friend", "f", "fr");
    }

    @Override
    public String usage() {
        return "add <ник> | remove <ник> | toggle <ник> | list | online | clear";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            list();
            return;
        }
        String sub = lower(args[0]);
        switch (sub) {
            case "add", "a", "+" -> {
                if (args.length < 2) {
                    throw error("Использование: friends add <ник>");
                }
                for (int i = 1; i < args.length; i++) {
                    add(args[i]);
                }
            }
            case "remove", "rem", "r", "del", "delete", "-" -> {
                if (args.length < 2) {
                    throw error("Использование: friends remove <ник>");
                }
                for (int i = 1; i < args.length; i++) {
                    if (FriendList.remove(args[i])) {
                        Reply.send(Reply.text("Удалён из друзей: ").append(name(args[i])));
                    } else {
                        Reply.error(args[i] + " не в друзьях");
                    }
                }
            }
            case "toggle", "t" -> {
                if (args.length < 2) {
                    throw error("Использование: friends toggle <ник>");
                }
                toggle(args[1]);
            }
            case "list", "l", "ls" -> list();
            case "clear" -> Reply.info("Список друзей очищен (" + FriendList.clear() + ")");
            case "online", "o" -> online();
            default -> {
                if (FriendList.valid(args[0])) {
                    toggle(args[0]);
                } else {
                    throw usageError();
                }
            }
        }
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index == 0) {
            List<String> out = new ArrayList<>(SUBS);
            out.addAll(Players.online());
            return out;
        }
        String sub = lower(args[0]);
        return switch (sub) {
            case "remove", "rem", "r", "del", "delete", "-" -> FriendList.all();
            case "add", "a", "+" -> Players.online().stream().filter(n -> !FriendList.is(n)).toList();
            case "toggle", "t" -> index == 1 ? Players.online() : List.of();
            default -> List.of();
        };
    }

    private static void toggle(String n) {
        if (FriendList.is(n)) {
            FriendList.remove(n);
            Reply.send(Reply.text("Удалён из друзей: ").append(name(n)));
        } else {
            add(n);
        }
    }

    private static void add(String n) {
        if (!FriendList.valid(n)) {
            Reply.error("Неверный ник: " + n);
        } else if (FriendList.add(n)) {
            Reply.send(Reply.text("Добавлен в друзья: ").append(name(n)));
        } else {
            Reply.error(n + " уже в друзьях");
        }
    }

    private static void list() {
        List<String> all = FriendList.all();
        if (all.isEmpty()) {
            Reply.send(Reply.text("Друзей пока нет. ").append(Reply.dim("friends add <ник> или СКМ по игроку")));
            return;
        }
        MutableText line = Reply.text("Друзья (" + all.size() + "): ");
        for (int i = 0; i < all.size(); i++) {
            if (i > 0) {
                line.append(Reply.dim(", "));
            }
            line.append(name(all.get(i)));
        }
        Reply.send(line);
    }

    private static void online() {
        List<String> here = Players.online().stream().filter(FriendList::is).toList();
        if (here.isEmpty()) {
            Reply.info("Никого из друзей нет на сервере");
            return;
        }
        MutableText line = Reply.text("На сервере (" + here.size() + "): ");
        for (int i = 0; i < here.size(); i++) {
            if (i > 0) {
                line.append(Reply.dim(", "));
            }
            line.append(name(here.get(i)));
        }
        Reply.send(line);
    }

    private static MutableText name(String n) {
        return Reply.colored(n, Friends.colour());
    }
}
