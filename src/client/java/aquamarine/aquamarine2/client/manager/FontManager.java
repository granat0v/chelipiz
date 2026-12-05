package aquamarine.aquamarine2.client.manager;

import aquamarine.aquamarine2.client.render.FontRenderer;

public class FontManager {
    private FontRenderer primary;
    private FontRenderer secondary;
    private boolean ready = false;

    public void ensureInit() {
        if (ready) return;
        // Fira Sans Medium (UI primary) + JetBrains Mono Medium (tabular readouts & badges)
        primary = new FontRenderer("/assets/aquamarine2/font/primary.ttf", 9.6f);
        secondary = new FontRenderer("/assets/aquamarine2/font/secondary.ttf", 9.0f);
        ready = true;
    }

    public FontRenderer primary() { ensureInit(); return primary; }
    public FontRenderer secondary() { ensureInit(); return secondary; }
}
