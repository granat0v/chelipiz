package zombie.client.module.impl;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;

/**
 * Dedicated client-styled Scoreboard module rendering all server lines, RGB colors, custom PUA glyphs,
 * and displaying the server/scoreboard title in its wrapped header when present.
 */
public final class Scoreboard extends Module {
    public static final Scoreboard INSTANCE = new Scoreboard();

    public final BoolSetting showHeader;
    public final BoolSetting showNumbers;

    private Scoreboard() {
        super("Scoreboard", "Кастомный скорборд с цветами, символами и названием сервера", Category.VISUALS);
        enabledByDefault();

        showHeader = add(new BoolSetting("Заголовок сервера", true));
        showNumbers = add(new BoolSetting("Очки справа", false));
    }
}
