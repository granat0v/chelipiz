package zombie.client.command.impl;

import zombie.client.command.Command;
import zombie.client.command.Reply;
import zombie.client.module.impl.Friends;
import zombie.client.social.FriendList;
import net.minecraft.text.MutableText;

import java.util.ArrayList;
import java.util.List;

/** {@code .friends add|remove|toggle|list|online|clear}, and {@code .friends <name>} toggles. */
public final class FriendsCommand extends Command {
    private static final List<String> SUBS = List.of("add", "remove", "toggle", "list", "online", "clear");

    public FriendsCommand() {
        super("friends", "Friends list", "friend", "f", "fr");
    }

    @Override
    public String usage() {
        return "add <name> | remove <name> | toggle <name> | list | online | clear";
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
                    throw error("Usage: friends add <name>");
                }
                for (int i = 1; i < args.length; i++) {
                    add(args[i]);
                }
            }
            case "remove", "rem", "r", "del", "delete", "-" -> {
                if (args.length < 2) {
                    throw error("Usage: friends remove <name>");
                }
                for (int i = 1; i < args.length; i++) {
                    if (FriendList.remove(args[i])) {
                        Reply.send(Reply.text("Removed from friends: ").append(name(args[i])));
                    } else {
                        Reply.error(args[i] + " is not a friend");
                    }
                }
            }
            case "toggle", "t" -> {
                if (args.length < 2) {
                    throw error("Usage: friends toggle <name>");
                }
                toggle(args[1]);
            }
            case "list", "l", "ls" -> list();
            case "clear" -> Reply.info("Friends list cleared (" + FriendList.clear() + ")");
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
            Reply.send(Reply.text("Removed from friends: ").append(name(n)));
        } else {
            add(n);
        }
    }

    private static void add(String n) {
        if (!FriendList.valid(n)) {
            Reply.error("Invalid name: " + n);
        } else if (FriendList.add(n)) {
            Reply.send(Reply.text("Added to friends: ").append(name(n)));
        } else {
            Reply.error(n + " is already a friend");
        }
    }

    private static void list() {
        List<String> all = FriendList.all();
        if (all.isEmpty()) {
            Reply.send(Reply.text("No friends yet. ").append(Reply.dim("friends add <name> or use MMB on a player")));
            return;
        }
        MutableText line = Reply.text("Friends (" + all.size() + "): ");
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
            Reply.info("None of your friends are on this server");
            return;
        }
        MutableText line = Reply.text("On this server (" + here.size() + "): ");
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
