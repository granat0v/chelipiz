package zombie.client.ui.clickgui;

import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Theme;

/** Shown when no page is open: a big emoticon and a quiet caption in the middle of the content. */
final class EmptyPage extends Page {
    @Override
    String title() {
        return "";
    }

    @Override
    int icon() {
        return Icons.SETTINGS;
    }

    @Override
    float render(Canvas c, float x, float y, float w, float viewH, float mx, float my, float dt, boolean live) {
        float cx = x + w * 0.5f;
        float cy = y + viewH * 0.5f;
        c.textCentered(Fonts.BRAND, ":p", cx, cy - 8f, 46f, Theme.TEXT_FAINT);
        c.textCentered(Fonts.TEXT, "пустенько…", cx, cy + 30f, Widgets.LABEL, Theme.TEXT_FAINT);
        return 0f;
    }
}
