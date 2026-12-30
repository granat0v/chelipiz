package zombie.client.command.impl;

import zombie.client.command.Command;
import zombie.client.command.Reply;
import zombie.client.module.ModuleManager;
import zombie.client.module.impl.Commands;

import java.util.List;

/** {@code .prefix <new>}: also in the settings of the ClickGui. */
public final class PrefixCommand extends Command {
    public PrefixCommand() {
        super("prefix", "Command prefix");
    }

    @Override
    public String usage() {
        return "<symbol>";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            Reply.send(Reply.text("Prefix: ").append(Reply.accent(Commands.prefix())));
            return;
        }
        String p = args[0];
        String refusal = Commands.refusal(p);
        if (refusal != null) {
            throw error(refusal);
        }
        Commands.setPrefix(p);
        ModuleManager.save();
        Reply.send(Reply.text("New prefix: ").append(Reply.accent(p)).append(Reply.dim("  e.g. " + p + "help")));
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        return index == 0 ? List.of(".", "-", "!", "#", "$", ";") : List.of();
    }
}
