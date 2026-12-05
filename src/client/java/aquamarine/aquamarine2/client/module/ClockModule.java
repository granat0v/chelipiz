package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.ui.hud.HudCard;
import aquamarine.aquamarine2.client.util.RollingCounter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Local clock HUD card with rolling digit transitions. */
public final class ClockModule extends HudElement {

    private static final DateTimeFormatter FMT_24_SEC = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final DateTimeFormatter FMT_24 = DateTimeFormatter.ofPattern("HH:mm");

    public final BooleanSetting seconds = new BooleanSetting("Show Seconds", true);

    private final RollingCounter timeCounter = new RollingCounter(8);
    private List<HudCard.Line> lines = List.of();
    private float latchedWidth = 88f;

    public ClockModule() {
        super("Clock", Anchor.TOP_LEFT, "Real-time clock card with rolling digit transitions");
        addSetting(seconds);
        enabled = false;
    }

    @Override
    public void measure() {
        String txt = LocalTime.now().format(seconds.get() ? FMT_24_SEC : FMT_24);
        lines = List.of(HudCard.Line.kvCounter("Time", txt, timeCounter));
        float[] sz = HudCard.measure(null, lines);
        if (sz[0] > latchedWidth || latchedWidth - sz[0] > 24f) latchedWidth = sz[0];
        this.width = latchedWidth;
        this.height = sz[1];
    }

    @Override
    public void renderHud(float alpha) {
        HudCard.draw(x, y, width, height, null, lines, alpha);
    }
}
