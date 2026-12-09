package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.config.ConfigManager;
import net.minecraft.text.MutableText;

import java.util.ArrayList;
import java.util.List;

/** {@code .cfg list|save|load|delete|rename|folder}. */
public final class ConfigCommand extends Command {
    private static final List<String> SUBS = List.of("list", "save", "load", "delete", "rename", "folder");

    public ConfigCommand() {
        super("cfg", "Конфиги", "config", "configs");
    }

    @Override
    public String usage() {
        return "list | save <имя> | load <имя> | delete <имя> | rename <имя> <новое> | folder";
    }

    @Override
    public void run(String[] args) throws CommandException {
        if (args.length == 0) {
            list();
            return;
        }
        String sub = lower(args[0]);
        String name = args.length > 1 ? join(args, 1) : null;
        switch (sub) {
            case "list", "ls", "l" -> list();
            case "save", "s" -> {
                String n = name != null ? name : (ConfigManager.active() != null ? ConfigManager.active() : ConfigManager.suggestName());
                String refusal = ConfigManager.refusal(n);
                if (refusal != null) {
                    throw error(refusal);
                }
                boolean existed = ConfigManager.exists(n);
                if (!ConfigManager.save(n)) {
                    throw error("Не удалось сохранить " + n);
                }
                Reply.send(Reply.text(existed ? "Конфиг перезаписан: " : "Конфиг сохранён: ").append(Reply.accent(n)));
            }
            case "load", "ld" -> {
                if (name == null) {
                    throw error("Использование: cfg load <имя>");
                }
                if (!ConfigManager.exists(name)) {
                    throw error("Нет конфига " + name);
                }
                if (!ConfigManager.load(name)) {
                    throw error("Не удалось загрузить " + name);
                }
                Reply.send(Reply.text("Конфиг загружен: ").append(Reply.accent(name)));
            }
            case "delete", "del", "remove", "rm" -> {
                if (name == null) {
                    throw error("Использование: cfg delete <имя>");
                }
                if (!ConfigManager.exists(name)) {
                    throw error("Нет конфига " + name);
                }
                ConfigManager.delete(name);
                Reply.send(Reply.text("Конфиг удалён: ").append(Reply.accent(name)));
            }
            case "rename", "mv" -> {
                if (args.length < 3) {
                    throw error("Использование: cfg rename <имя> <новое>");
                }
                if (!ConfigManager.exists(args[1])) {
                    throw error("Нет конфига " + args[1]);
                }
                String to = join(args, 2);
                String refusal = ConfigManager.refusal(to);
                if (refusal != null) {
                    throw error(refusal);
                }
                if (!ConfigManager.rename(args[1], to)) {
                    throw error("Не удалось переименовать");
                }
                Reply.send(Reply.text("Переименован: ").append(Reply.accent(args[1])).append(Reply.dim(" → "))
                        .append(Reply.accent(to)));
            }
            case "folder", "dir", "open" -> {
                ConfigManager.openFolder();
                Reply.info("Папка конфигов открыта");
            }
            default -> throw usageError();
        }
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        if (index == 0) {
            return SUBS;
        }
        String sub = lower(args[0]);
        if (index == 1 && List.of("load", "ld", "delete", "del", "remove", "rm", "rename", "mv", "save", "s").contains(sub)) {
            List<String> out = new ArrayList<>();
            for (ConfigManager.Entry e : ConfigManager.list()) {
                out.add(e.name());
            }
            return out;
        }
        return List.of();
    }

    private static void list() {
        List<ConfigManager.Entry> all = ConfigManager.list();
        if (all.isEmpty()) {
            Reply.send(Reply.text("Конфигов пока нет. ").append(Reply.dim("cfg save <имя>")));
            return;
        }
        String active = ConfigManager.active();
        MutableText line = Reply.text("Конфиги (" + all.size() + "): ");
        for (int i = 0; i < all.size(); i++) {
            if (i > 0) {
                line.append(Reply.dim(", "));
            }
            String n = all.get(i).name();
            line.append(n.equalsIgnoreCase(active == null ? "" : active) ? Reply.accent(n) : Reply.text(n));
        }
        Reply.send(line);
    }

    private static String join(String[] args, int from) {
        return String.join(" ", java.util.Arrays.copyOfRange(args, from, args.length));
    }
}
