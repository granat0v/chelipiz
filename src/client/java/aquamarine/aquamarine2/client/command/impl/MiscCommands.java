package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

import java.util.List;
import java.util.Locale;

/** Small commands: {@code .coords}, {@code .clear}. */
public final class MiscCommands {
    private MiscCommands() {
    }

    public static List<Command> all() {
        return List.of(new Coords(), new Clear());
    }

    static final class Coords extends Command {
        Coords() {
            super("coords", "Скопировать координаты", "pos", "xyz");
        }

        @Override
        public String usage() {
            return "";
        }

        @Override
        public void run(String[] args) throws CommandException {
            MinecraftClient mc = MinecraftClient.getInstance();
            ClientPlayerEntity p = mc.player;
            if (p == null) {
                throw error("Нужно быть в мире");
            }
            String s = String.format(Locale.ROOT, "%d %d %d", (int) Math.floor(p.getX()), (int) Math.floor(p.getY()),
                    (int) Math.floor(p.getZ()));
            mc.keyboard.setClipboard(s);
            Reply.send(Reply.text("Скопировано: ").append(Reply.accent(s)));
        }
    }

    static final class Clear extends Command {
        Clear() {
            super("clear", "Очистить чат", "cls");
        }

        @Override
        public String usage() {
            return "";
        }

        @Override
        public void run(String[] args) {
            MinecraftClient.getInstance().inGameHud.getChatHud().clear(false);
        }
    }
}
