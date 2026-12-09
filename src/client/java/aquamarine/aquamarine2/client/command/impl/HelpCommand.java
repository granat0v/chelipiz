package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.CommandManager;
import aquamarine.aquamarine2.client.command.Reply;

import java.util.ArrayList;
import java.util.List;

/** {@code .help [command]}. */
public final class HelpCommand extends Command {
    public HelpCommand() {
        super("help", "Список команд", "h", "?");
    }

    @Override
    public String usage() {
        return "[команда]";
    }

    @Override
    public void run(String[] args) throws CommandException {
        String p = CommandManager.prefix();
        if (args.length > 0) {
            Command c = CommandManager.find(args[0]);
            if (c == null) {
                throw error("Нет такой команды: " + args[0]);
            }
            Reply.send(Reply.accent(p + c.name()).append(Reply.dim(" — " + c.description())));
            Reply.send(Reply.text(p + c.name() + " " + c.usage()));
            if (!c.aliases().isEmpty()) {
                Reply.send(Reply.dim("Также: " + String.join(", ", c.aliases())));
            }
            return;
        }
        Reply.send(Reply.text("Команды (Tab дополняет):"));
        for (Command c : CommandManager.all()) {
            Reply.send(Reply.accent(p + c.name()).append(Reply.dim(" — " + c.description())));
        }
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index != 0) {
            return List.of();
        }
        List<String> out = new ArrayList<>();
        for (Command c : CommandManager.all()) {
            out.add(c.name());
        }
        return out;
    }
}
