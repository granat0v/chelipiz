package zombie.client.command.impl;

import zombie.client.command.Command;
import zombie.client.command.Reply;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;

import java.util.List;

/** {@code .toggle <module> [on|off]}. */
public final class ToggleCommand extends Command {
    public ToggleCommand() {
        super("toggle", "Turn a module on or off", "t");
    }

    @Override
    public String usage() {
        return "<module> [on | off]";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            throw usageError();
        }
        Module m = Modules.find(args[0]);
        if (m == null || m.isSettingsOnly()) {
            throw error("No such module: " + args[0]);
        }
        if (args.length > 1) {
            String v = lower(args[1]);
            if (v.equals("on") || v.equals("1") || v.equals("true")) {
                m.setEnabled(true);
            } else if (v.equals("off") || v.equals("0") || v.equals("false")) {
                m.setEnabled(false);
            } else {
                throw usageError();
            }
        } else {
            m.toggle();
        }
        ModuleManager.save();
        Reply.send(Reply.text(m.name() + " ").append(m.isEnabled() ? Reply.colored("enabled", Reply.GOOD)
                : Reply.colored("disabled", Reply.ERROR)));
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index == 0) {
            return Modules.names();
        }
        return index == 1 ? List.of("on", "off") : List.of();
    }
}
