package aquamarine.aquamarine2.client.ui.theme;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Built-in themes. Each one is four seed colors: panel background, text and the two logo colors;
 * everything else is derived with contrast checks in {@link ThemeData#derive}.
 */
public final class Presets {
    private static final List<ThemeData> ALL = new ArrayList<>();

    static {
        // dark
        dark("Аквамарин", 0x0E1215, 0xEDF2F1, 0x62E6C4, 0x4FB3E8);
        dark("Графит", 0x131314, 0xEDEDED, 0xD4D4D8, 0x8E8E96);
        dark("Полночь", 0x0B0D14, 0xEEF0F5, 0x6EA8FF, 0x9B8CFF);
        dark("Глубина", 0x07121A, 0xE6F1F5, 0x3CC8E0, 0x2F7FD6);
        dark("Хвоя", 0x0F1411, 0xE9F0EA, 0x7FCF8A, 0xC8D86A);
        dark("Мох", 0x12140F, 0xECEEE4, 0xA8C26A, 0x6FA85A);
        dark("Янтарь", 0x15110C, 0xF2EBDF, 0xF2A93B, 0xE8743B);
        dark("Угли", 0x140F0E, 0xF1E7E3, 0xFF7A50, 0xF2B35B);
        dark("Вишня", 0x160D11, 0xF4E8EC, 0xF2577A, 0xFF9A6B);
        dark("Роза", 0x150F12, 0xF3EAEE, 0xF48FB1, 0xC99BF0);
        dark("Сирень", 0x120F17, 0xEEEAF5, 0xB39DFF, 0x7FB2FF);
        dark("Индиго", 0x0D0E1A, 0xECEDF7, 0x7C83FF, 0x5EC8FF);
        dark("Лёд", 0x0C1114, 0xEAF3F6, 0x9FE3FF, 0xCDE8FF);
        dark("Сияние", 0x0A1210, 0xE8F3EF, 0x5AF2A6, 0x6AB8FF);
        dark("Пустыня", 0x17130E, 0xF3ECE0, 0xE2B872, 0xC98552);
        dark("Кофе", 0x16110E, 0xEFE6DD, 0xC89B6D, 0xE3C08F);
        dark("Бронза", 0x14110D, 0xF0E8DC, 0xCD9A5B, 0xE6C27A);
        dark("Медь", 0x15100D, 0xF2E7DF, 0xE08A5A, 0xF0B27A);
        dark("Лава", 0x120B0A, 0xF5E6E1, 0xFF5A36, 0xFFB13B);
        dark("Неон", 0x0B0B10, 0xF0F0F5, 0x39FFB0, 0x3FD0FF);
        dark("Океан", 0x0A1018, 0xE8EFF7, 0x4DA3FF, 0x39D5C9);
        dark("Шторм", 0x101317, 0xE6EAEE, 0x8AA4BF, 0xC2D0DD);
        dark("Сумерки", 0x13111A, 0xEEEBF4, 0xFF9E7A, 0xB88CFF);
        dark("Терминал", 0x0A0F0A, 0xD8F5D8, 0x4AF26E, 0xA8F24A);
        dark("Космос", 0x08080D, 0xECECF4, 0xC6B7FF, 0x7FD8FF);
        dark("Оливка", 0x12130D, 0xECEDE2, 0xB5B95A, 0xD9B85A);
        dark("Дюна", 0x15130F, 0xF1ECE4, 0xD9B98C, 0xA88C6A);
        dark("Бордо", 0x140B0D, 0xF3E6E8, 0xD9506B, 0xE89A6B);
        dark("Изумруд", 0x0B1410, 0xE6F4EC, 0x36D399, 0x2BB3A3);
        dark("Сапфир", 0x0A0F1A, 0xE8EDF8, 0x4A7DFF, 0x49B6FF);
        dark("Чернила", 0x0D0F13, 0xE9ECF1, 0xA3B3CC, 0x6F86A8);
        dark("Мандарин", 0x15100B, 0xF3EBE2, 0xFF9F43, 0xFFC94A);
        // light
        light("Бумага", 0xF7F4EE, 0x1F1B16, 0xC2410C, 0xD97706);
        light("Мел", 0xFAFAFA, 0x171717, 0x0F766E, 0x0E7490);
        light("Утро", 0xF5F7FA, 0x111827, 0x2563EB, 0x0891B2);
        light("Мята", 0xF1F8F5, 0x10241D, 0x0F9D74, 0x2C8FBF);
        light("Персик", 0xFBF3EE, 0x2A1A14, 0xE0603A, 0xD9932F);
        light("Лаванда", 0xF5F3FA, 0x1D1830, 0x6D4FD8, 0x2F7FD6);
        light("Сакура", 0xFBF2F5, 0x2B1720, 0xD6336C, 0xE67E3B);
        light("Лён", 0xF5F1E8, 0x24201A, 0x8A6D2B, 0xB5652B);
        light("Небо", 0xF0F6FB, 0x0F2133, 0x0077CC, 0x00A3A3);
        light("Лимон", 0xFAF8EC, 0x23210F, 0xA16207, 0xCA8A04);
        light("Шалфей", 0xF2F5F0, 0x1A2418, 0x4D7C3A, 0x8A9A2E);
        light("Фарфор", 0xF6F8FA, 0x141A22, 0x1E5AA8, 0x3A86C8);
        light("Песок", 0xF6F0E6, 0x2A2117, 0xB45309, 0x92400E);
        light("Иней", 0xF3F7F9, 0x10202A, 0x0E7C9A, 0x4F6BD8);
        light("Коралл", 0xFDF3F1, 0x2B1714, 0xE2483D, 0xF08A3C);
        light("Ирис", 0xF4F2FB, 0x1C1733, 0x5B47C9, 0xB03A9C);
        light("Облако", 0xF7F7F8, 0x1C1C22, 0x52525B, 0x8B8B94);
        light("Бамбук", 0xF3F6EC, 0x1B2410, 0x3F8F2F, 0x9AAE2F);
    }

    private Presets() {
    }

    private static void dark(String name, int bg, int text, int accent, int accent2) {
        ALL.add(ThemeData.derive(name, true, bg, text, accent, accent2));
    }

    private static void light(String name, int bg, int text, int accent, int accent2) {
        ALL.add(ThemeData.derive(name, false, bg, text, accent, accent2));
    }

    public static List<ThemeData> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static ThemeData byName(String name) {
        for (ThemeData theme : ALL) {
            if (theme.name.equals(name)) {
                return theme;
            }
        }
        return null;
    }

    public static ThemeData fallback() {
        return ALL.get(0);
    }
}
