package aquamarine.aquamarine2.client.hud;

import java.util.ArrayList;
import java.util.List;

/** Stack of slide-in notifications (bottom-right by default). */
public final class NotificationManager {
    private NotificationManager() {
    }

    public enum Type {
        INFO, SUCCESS, WARNING, ERROR
    }

    public static final class Notification {
        public final String title;
        public final String text;
        public final Type type;
        public final long createdMs;
        public float progress;

        Notification(String title, String text, Type type) {
            this.title = title;
            this.text = text;
            this.type = type;
            this.createdMs = System.currentTimeMillis();
        }
    }

    private static final List<Notification> LIST = new ArrayList<>();

    public static void add(String title, String text, Type type) {
        LIST.add(new Notification(title, text, type));
        while (LIST.size() > 5) LIST.remove(0);
    }

    public static void add(String title, String text) {
        add(title, text, Type.INFO);
    }

    public static List<Notification> list() {
        return LIST;
    }

    public static void tick(float durationSec) {
        long now = System.currentTimeMillis();
        LIST.removeIf(n -> now - n.createdMs > durationSec * 1000f);
    }
}
