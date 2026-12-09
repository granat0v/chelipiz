package aquamarine.aquamarine2.client.command.impl;

import aquamarine.aquamarine2.client.command.Command;
import aquamarine.aquamarine2.client.command.Reply;
import aquamarine.aquamarine2.client.gps.Gps;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

import java.util.List;

/** {@code .gps <x> <z>}, {@code .gps <x> <y> <z>}, {@code .gps off}; {@code ~} means the current coordinate. */
public final class GpsCommand extends Command {
    public GpsCommand() {
        super("gps", "Навигация к координатам", "nav", "goto");
    }

    @Override
    public String usage() {
        return "<x> <z> | <x> <y> <z> | off";
    }

    @Override
    public void run(String[] args) throws CommandException {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (args.length == 0) {
            if (Gps.active()) {
                Reply.send(Reply.text("Цель: ").append(Reply.accent(Gps.describe())));
            } else {
                throw usageError();
            }
            return;
        }
        String first = lower(args[0]);
        if (first.equals("off") || first.equals("stop") || first.equals("clear") || first.equals("выкл")) {
            if (!Gps.active()) {
                Reply.info("Цели нет");
                return;
            }
            Gps.clear();
            Reply.info("Навигация выключена");
            return;
        }
        if (player == null) {
            throw error("Нужно быть в мире");
        }
        if (args.length == 2) {
            double x = coord(args[0], player.getX());
            double z = coord(args[1], player.getZ());
            Gps.set(x, null, z, Gps.dimensionOf(player));
        } else if (args.length == 3) {
            double x = coord(args[0], player.getX());
            double y = coord(args[1], player.getY());
            double z = coord(args[2], player.getZ());
            Gps.set(x, y, z, Gps.dimensionOf(player));
        } else {
            throw usageError();
        }
        Reply.send(Reply.text("Навигация к ").append(Reply.accent(Gps.describe())));
    }

    private static double coord(String s, double current) throws CommandException {
        try {
            if (s.startsWith("~")) {
                return current + (s.length() > 1 ? Double.parseDouble(s.substring(1)) : 0.0);
            }
            return Double.parseDouble(s.replace(',', '.'));
        } catch (NumberFormatException e) {
            throw error("Не число: " + s);
        }
    }

    @Override
    public List<String> suggest(String[] args, int index) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (index == 0) {
            if (player == null) {
                return List.of("off");
            }
            return List.of("off", "~", String.valueOf((int) Math.floor(player.getX())));
        }
        if (player == null || index > 2) {
            return List.of();
        }
        if (index == 1) {
            return List.of("~", String.valueOf((int) Math.floor(player.getZ())), String.valueOf((int) Math.floor(player.getY())));
        }
        return List.of("~", String.valueOf((int) Math.floor(player.getZ())));
    }
}
