package aquamarine.aquamarine2.client.util;

public final class I18nClient {
    public enum Lang {
        RU("RU", "Русский"),
        EN("EN", "English");

        private final String code;
        private final String label;

        Lang(String code, String label) {
            this.code = code;
            this.label = label;
        }

        public String code() {
            return code;
        }

        public String label() {
            return label;
        }
    }

    private static Lang currentLang = Lang.RU;

    private I18nClient() {
    }

    public static Lang getLang() {
        return currentLang;
    }

    public static void setLang(Lang lang) {
        if (lang != null) {
            currentLang = lang;
        }
    }

    public static void toggleLang() {
        currentLang = (currentLang == Lang.RU) ? Lang.EN : Lang.RU;
    }

    public static boolean isRussian() {
        return currentLang == Lang.RU;
    }

    public static String tr(String ru, String en) {
        return currentLang == Lang.RU ? ru : en;
    }
}
