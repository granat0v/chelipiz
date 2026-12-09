package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.Commands;

import java.util.List;

/** {@code .prefix <new>}: also in the settings of the ClickGui. */
public final class PrefixCommand extends Command {
    public PrefixCommand() {
        super("prefix", "Префикс команд");
    }

    @Override
    public String usage() {
        return "<символ>";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            Reply.send(Reply.text("Префикс: ").append(Reply.accent(Commands.prefix())));
            return;
        }
        String p = args[0];
        String refusal = Commands.refusal(p);
        if (refusal != null) {
            throw error(refusal);
        }
        Commands.setPrefix(p);
        ModuleManager.save();
        Reply.send(Reply.text("Новый префикс: ").append(Reply.accent(p)).append(Reply.dim("  например " + p + "help")));
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        return index == 0 ? List.of(".", "-", "!", "#", "$", ";") : List.of();
    }
}
