package aquamarine.aquamarine2.client.command;

import aquamarine.aquamarine2.client.command.impl.BindCommand;
import aquamarine.aquamarine2.client.command.impl.ConfigCommand;
import aquamarine.aquamarine2.client.command.impl.FriendsCommand;
import aquamarine.aquamarine2.client.command.impl.GpsCommand;
import aquamarine.aquamarine2.client.command.impl.HelpCommand;
import aquamarine.aquamarine2.client.command.impl.MiscCommands;
import aquamarine.aquamarine2.client.command.impl.PrefixCommand;
import aquamarine.aquamarine2.client.command.impl.ToggleCommand;
import aquamarine.aquamarine2.client.module.impl.Commands;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Our chat commands: the registry, running a typed line, and the suggestions shown by the vanilla suggestion list
 * (hooked in {@code ChatInputSuggestorMixin}) while a line starting with the prefix is typed.
 */
public final class CommandManager {
    private static final Logger LOG = LoggerFactory.getLogger("aquamarine2/commands");
    private static final List<Command> COMMANDS = new ArrayList<>();

    static {
        COMMANDS.add(new HelpCommand());
        COMMANDS.add(new FriendsCommand());
        COMMANDS.add(new ConfigCommand());
        COMMANDS.add(new GpsCommand());
        COMMANDS.add(new BindCommand());
        COMMANDS.add(new ToggleCommand());
        COMMANDS.add(new PrefixCommand());
        COMMANDS.addAll(MiscCommands.all());
    }

    private CommandManager() {
    }

    public static List<Command> all() {
        return Collections.unmodifiableList(COMMANDS);
    }

    public static String prefix() {
        return Commands.prefix();
    }

    public static Command find(String word) {
        for (Command c : COMMANDS) {
            if (c.matches(word)) {
                return c;
            }
        }
        return null;
    }

    /** True when the line is ours (it must not be sent then). */
    public static boolean handle(String message) {
        String prefix = prefix();
        if (!message.startsWith(prefix) || message.length() <= prefix.length()
                || message.startsWith(prefix + prefix) || Character.isWhitespace(message.charAt(prefix.length()))) {
            return false;
        }
        String body = message.substring(prefix.length()).trim();
        String[] words = body.split("\\s+");
        Command command = find(words[0]);
        if (command == null) {
            Reply.error("Нет такой команды: " + words[0] + ". Все команды: " + prefix + "help");
            return true;
        }
        String[] args = new String[words.length - 1];
        System.arraycopy(words, 1, args, 0, args.length);
        try {
            command.run(args);
        } catch (Command.CommandException e) {
            Reply.error(e.getMessage());
        } catch (RuntimeException e) {
            LOG.warn("Command {} failed", command.name(), e);
            Reply.error("Команда не выполнилась: " + e.getClass().getSimpleName());
        }
        return true;
    }

    /** Whether suggestions for this line are ours. */
    public static boolean owns(String text) {
        String prefix = prefix();
        return text.startsWith(prefix) && !text.startsWith(prefix + prefix)
                && (text.length() == prefix.length() || !Character.isWhitespace(text.charAt(prefix.length())));
    }

    /** Suggestions for the text before the cursor. */
    public static Suggestions suggest(String text, int cursor) {
        String before = text.substring(0, Math.max(0, Math.min(cursor, text.length())));
        String prefix = prefix();
        String body = before.substring(Math.min(prefix.length(), before.length()));
        int space = body.indexOf(' ');
        if (space < 0) {
            SuggestionsBuilder b = new SuggestionsBuilder(before, prefix.length());
            String typed = lower(body);
            for (Command c : COMMANDS) {
                if (c.name().startsWith(typed)) {
                    b.suggest(c.name());
                }
            }
            if (b.getRemaining().isEmpty()) {
                return b.build();
            }
            for (Command c : COMMANDS) {
                for (String alias : c.aliases()) {
                    if (alias.startsWith(typed) && !c.name().startsWith(typed)) {
                        b.suggest(alias);
                    }
                }
            }
            return b.build();
        }
        Command command = find(body.substring(0, space));
        int start = before.lastIndexOf(' ') + 1;
        SuggestionsBuilder b = new SuggestionsBuilder(before, start);
        if (command == null) {
            return b.build();
        }
        String rest = body.substring(space + 1);
        String[] args = rest.split(" ", -1);
        String typed = lower(args[args.length - 1]);
        Set<String> seen = new LinkedHashSet<>();
        try {
            for (String candidate : command.suggest(args, args.length - 1)) {
                if (candidate != null && lower(candidate).startsWith(typed) && seen.add(candidate)) {
                    b.suggest(candidate);
                }
            }
        } catch (RuntimeException e) {
            LOG.debug("Suggestions of {} failed", command.name(), e);
        }
        return b.build();
    }

    /** Grey hint under the chat line: the usage of the command being typed, or null. */
    public static String hint(String text) {
        String prefix = prefix();
        if (!owns(text)) {
            return null;
        }
        String body = text.substring(prefix.length());
        int space = body.indexOf(' ');
        if (space < 0) {
            return null;
        }
        Command command = find(body.substring(0, space));
        if (command == null) {
            return "Нет такой команды: " + body.substring(0, space);
        }
        return prefix + command.name() + " " + command.usage();
    }

    private static String lower(String s) {
        return s.toLowerCase(Locale.ROOT);
    }
}
