package zombie.client.module.impl.visual;

import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ColorSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.module.setting.StringSetting;

/**
 * Shows another name instead of your own everywhere your name appears — chat, mentions, scoreboard,
 * tab list, HUD — with a static color or an animated gradient between two chosen colors. The same
 * module hides passwords typed into /reg, /login, /l, /register and /changepassword behind
 * asterisks, in the input field and in the chat.
 */
public final class NameProtect extends Module {
    private static NameProtect instance;

    private final StringSetting nick = add(new StringSetting("Ник", "Player")
            .editable(16, cp -> Character.isLetterOrDigit(cp) || cp == '_').notEmpty()
            .describe("Какое имя показывать вместо настоящего"));
    private final ColorSetting color = add(new ColorSetting("Цвет ника", 0x55FFFF, false)
            .describe("Цвет подставного ника"));
    private final BoolSetting dynamicColor = add(new BoolSetting("Динамичный цвет", false)
            .describe("Ник переливается градиентом между двумя цветами"));
    private final ColorSetting secondColor = add(new ColorSetting("Второй цвет", 0xFF55FF, false)
            .visibleWhen(dynamicColor::enabled));
    private final NumberSetting speed = add(new NumberSetting("Скорость перелива", 1.0, 0.1, 3.0, 0.1, "x")
            .visibleWhen(dynamicColor::enabled));
    private final BoolSetting hidePassword = add(new BoolSetting("Скрывать пароль", true)
            .describe("Пароли в /reg, /login, /l, /register, /changepassword показываются звёздочками"));

    public NameProtect() {
        super("NameProtect", "Подменяет ваш ник везде и скрывает пароли в командах авторизации", Category.VISUALS);
        instance = this;
    }

    @Override
    public String suffix() {
        return nick.get();
    }

    /** The module when it is on, otherwise null. */
    public static NameProtect active() {
        NameProtect m = instance;
        return m != null && m.isEnabled() ? m : null;
    }

    public String fakeName() {
        return nick.get();
    }

    public int colorArgb() {
        return color.argb();
    }

    public int secondColorArgb() {
        return secondColor.argb();
    }

    public boolean dynamic() {
        return dynamicColor.enabled();
    }

    public double speed() {
        return speed.get();
    }

    public boolean hidePasswords() {
        return hidePassword.enabled();
    }

    /** True when the nick replacement has something to replace. */
    public boolean nickActive() {
        String real = zombie.client.util.NameProtectText.realName();
        String fake = nick.get();
        return real != null && !fake.isEmpty() && !fake.equals(real);
    }
}
