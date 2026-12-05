package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.gui.Anim;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/** Slide-in notifications shown in the HUD. */
public final class NotificationManager {
    public static final class Notification {
        public final String title;
        public final String body;
        public final int accent;
        public final Anim slide = new Anim(0, 9);
        public final Anim fade = new Anim(0, 9);
        public double age;
        public boolean dismissing;

        Notification(String title, String body, int accent) {
            this.title = title;
            this.body = body;
            this.accent = accent;
        }
    }

    private static final List<Notification> ACTIVE = new ArrayList<>();

    private NotificationManager() {
    }

    public static void show(String title, String body, int accent) {
        Notification n = new Notification(title, body, accent);
        ACTIVE.add(n);
        n.slide.setTarget(1);
        n.fade.setTarget(1);
        while (ACTIVE.size() > 5) {
            ACTIVE.remove(0);
        }
    }

    public static List<Notification> update(double dt) {
        Iterator<Notification> it = ACTIVE.iterator();
        while (it.hasNext()) {
            Notification n = it.next();
            n.age += dt;
            if (!n.dismissing && n.age > 4.2) {
                n.dismissing = true;
                n.slide.setTarget(0);
                n.fade.setTarget(0);
            }
            n.slide.update(dt);
            n.fade.update(dt);
            if (n.dismissing && n.fade.isDone() && n.slide.isDone()) {
                it.remove();
            }
        }
        return ACTIVE;
    }
}
