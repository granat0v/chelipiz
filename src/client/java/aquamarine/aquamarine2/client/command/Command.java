package aquamarine.aquamarine2.client.command;

import java.util.List;
import java.util.Locale;

/**
 * A client command: typed in the chat after the prefix, never sent to the server. Arguments are the words after
 * the name; {@link #suggest} feeds the vanilla suggestion list while typing.
 */
public abstract class Command {
    private final String name;
    private final List<String> aliases;
    private final String description;

    protected Command(String name, String description, String... aliases) {
        this.name = name;
        this.description = description;
        this.aliases = List.of(aliases);
    }

    public final String name() {
        return name;
    }

    public final List<String> aliases() {
        return aliases;
    }

    public final String description() {
        return description;
    }

    /** Arguments as shown in the help and the hint under the chat line, e.g. {@code "<x> <z> | off"}. */
    public abstract String usage();

    public abstract void run(String[] args) throws CommandException;

    /**
     * Candidates for the argument at {@code index} ({@code args} holds everything typed so far, the last one possibly
     * partial). Filtering by what was typed is done by the caller.
     */
    public List<String> suggest(String[] args, int index) {
        return List.of();
    }

    public final boolean matches(String word) {
        String w = word.toLowerCase(Locale.ROOT);
        if (name.equals(w)) {
            return true;
        }
        for (String alias : aliases) {
            if (alias.equals(w)) {
                return true;
            }
        }
        return false;
    }

    /** Thrown with a message for the user. */
    public static final class CommandException extends Exception {
        public CommandException(String message) {
            super(message, null, false, false);
        }
    }

    protected static CommandException error(String message) {
        return new CommandException(message);
    }

    protected final CommandException usageError() {
        return new CommandException("Использование: " + CommandManager.prefix() + name + " " + usage());
    }

    protected static String lower(String s) {
        return s.toLowerCase(Locale.ROOT);
    }
}
