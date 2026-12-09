package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;

import java.util.List;

/** {@code .toggle <module> [on|off]}. */
public final class ToggleCommand extends Command {
    public ToggleCommand() {
        super("toggle", "Включить или выключить модуль", "t");
    }

    @Override
    public String usage() {
        return "<модуль> [on | off]";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            throw usageError();
        }
        Module m = Modules.find(args[0]);
        if (m == null || m.isSettingsOnly()) {
            throw error("Нет такого модуля: " + args[0]);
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
        Reply.send(Reply.text(m.name() + " ").append(m.isEnabled() ? Reply.colored("включён", Reply.GOOD)
                : Reply.colored("выключен", Reply.ERROR)));
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index == 0) {
            return Modules.names();
        }
        return index == 1 ? List.of("on", "off") : List.of();
    }
}
