package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.MutableText;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** {@code .bind <module> <key>}, {@code .bind <module> none}, {@code .bind list}. */
public final class BindCommand extends Command {
    private static final Map<String, String> ALIASES = Map.ofEntries(
            Map.entry("rshift", "right.shift"), Map.entry("lshift", "left.shift"),
            Map.entry("rctrl", "right.control"), Map.entry("lctrl", "left.control"),
            Map.entry("ralt", "right.alt"), Map.entry("lalt", "left.alt"),
            Map.entry("del", "delete"), Map.entry("ins", "insert"), Map.entry("esc", "escape"),
            Map.entry("pgup", "page.up"), Map.entry("pgdn", "page.down"), Map.entry("caps", "caps.lock"),
            Map.entry("up", "up"), Map.entry("down", "down"), Map.entry("left", "left"), Map.entry("right", "right"));

    public BindCommand() {
        super("bind", "Клавиша модуля", "b");
    }

    @Override
    public String usage() {
        return "<модуль> <клавиша> | <модуль> none | list";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0 || lower(args[0]).equals("list")) {
            list();
            return;
        }
        Module m = Modules.find(args[0]);
        if (m == null) {
            throw error("Нет такого модуля: " + args[0]);
        }
        BindSetting bind = m.bind();
        if (args.length == 1) {
            Reply.send(Reply.text(m.name() + ": ").append(Reply.accent(keyName(bind.key()))));
            return;
        }
        String k = lower(args[1]);
        if (k.equals("none") || k.equals("clear") || k.equals("unbind") || k.equals("-")) {
            bind.set(BindSetting.NONE);
            ModuleManager.save();
            Reply.send(Reply.text("Клавиша снята: ").append(Reply.accent(m.name())));
            return;
        }
        int code = parse(k);
        if (code == InputUtil.UNKNOWN_KEY.getCode()) {
            throw error("Не знаю клавишу " + args[1]);
        }
        bind.set(code);
        ModuleManager.save();
        Reply.send(Reply.text(m.name() + " → ").append(Reply.accent(keyName(code))));
    }

    static int parse(String k) {
        String id = ALIASES.getOrDefault(k, k);
        try {
            return InputUtil.fromTranslationKey("key.keyboard." + id).getCode();
        } catch (RuntimeException e) {
            return InputUtil.UNKNOWN_KEY.getCode();
        }
    }

    static String keyName(int code) {
        if (code < 0) {
            return "нет";
        }
        return InputUtil.Type.KEYSYM.createFromCode(code).getLocalizedText().getString();
    }

    private static void list() {
        MutableText line = Reply.text("Клавиши: ");
        int n = 0;
        for (Module m : ModuleManager.all()) {
            if (m.bind().key() < 0) {
                continue;
            }
            if (n++ > 0) {
                line.append(Reply.dim(", "));
            }
            line.append(Reply.text(m.name() + " ")).append(Reply.accent(keyName(m.bind().key())));
        }
        if (n == 0) {
            Reply.info("Клавиш нет");
            return;
        }
        Reply.send(line);
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index == 0) {
            List<String> out = new ArrayList<>();
            out.add("list");
            out.addAll(Modules.names());
            return out;
        }
        if (index == 1) {
            List<String> out = new ArrayList<>(List.of("none", "rshift", "rctrl", "ralt", "insert", "delete", "home", "end"));
            for (char ch = 'a'; ch <= 'z'; ch++) {
                out.add(String.valueOf(ch));
            }
            for (int i = 1; i <= 12; i++) {
                out.add("f" + i);
            }
            for (int i = 0; i <= 9; i++) {
                out.add(String.valueOf(i));
            }
            return out;
        }
        return List.of();
    }
}
