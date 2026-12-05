package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.I18nClient;

public final class ClientTheme {
    public enum Group {
        AQUAMARINE("Aquamarine", "Aquamarine"),
        OBSIDIAN("Тёмные", "Obsidian"),
        ARCTIC("Океан и лёд", "Ocean & Ice"),
        BOTANICAL("Природа", "Botanical"),
        EMBER("Тёплые", "Warm & Ember"),
        MONOCHROME("Монохром", "Monochrome"),
        LIGHT("Светлые", "Light Glass"),
        CUSTOM("Свои темы", "Custom");

        private final String ru;
        private final String en;

        Group(String ru, String en) {
            this.ru = ru;
            this.en = en;
        }

        public String label() {
            return I18nClient.tr(ru, en);
        }
    }

    private String id;
    private String nameRu;
    private String nameEn;
    private Group group;
    private int accent1;
    private int accent2;
    private int surfaceBase;
    private int headerTone;
    private int cardSurface;
    private int cardHover;
    private int textPrimary;
    private int textSecondary;
    private int textMuted;
    private int borderHairline;
    private boolean light;
    private boolean custom;

    public ClientTheme(
            String id,
            String nameRu,
            String nameEn,
            Group group,
            int accent1,
            int accent2,
            int surfaceBase,
            int headerTone,
            int cardSurface,
            int cardHover,
            int textPrimary,
            int textSecondary,
            int textMuted,
            int borderHairline,
            boolean light,
            boolean custom
    ) {
        this.id = id;
        this.nameRu = nameRu;
        this.nameEn = nameEn;
        this.group = group;
        this.accent1 = accent1;
        this.accent2 = accent2;
        this.surfaceBase = surfaceBase;
        this.headerTone = headerTone;
        this.cardSurface = cardSurface;
        this.cardHover = cardHover;
        this.textPrimary = textPrimary;
        this.textSecondary = textSecondary;
        this.textMuted = textMuted;
        this.borderHairline = borderHairline;
        this.light = light;
        this.custom = custom;
    }

    public ClientTheme copyAsCustom(String newId, String customName) {
        return new ClientTheme(
                newId,
                customName,
                customName,
                Group.CUSTOM,
                accent1,
                accent2,
                surfaceBase,
                headerTone,
                cardSurface,
                cardHover,
                textPrimary,
                textSecondary,
                textMuted,
                borderHairline,
                light,
                true
        );
    }

    public String id() {
        return id;
    }

    public String displayName() {
        return I18nClient.tr(nameRu, nameEn);
    }

    public String nameRu() {
        return nameRu;
    }

    public String nameEn() {
        return nameEn;
    }

    public void setName(String name) {
        this.nameRu = name;
        this.nameEn = name;
    }

    public Group group() {
        return group;
    }

    public int accent1() {
        return accent1;
    }

    public void setAccent1(int accent1) {
        this.accent1 = accent1;
    }

    public int accent2() {
        return accent2;
    }

    public void setAccent2(int accent2) {
        this.accent2 = accent2;
    }

    public int surfaceBase() {
        return surfaceBase;
    }

    public void setSurfaceBase(int surfaceBase) {
        this.surfaceBase = surfaceBase;
    }

    public int headerTone() {
        return headerTone;
    }

    public void setHeaderTone(int headerTone) {
        this.headerTone = headerTone;
    }

    public int cardSurface() {
        return cardSurface;
    }

    public void setCardSurface(int cardSurface) {
        this.cardSurface = cardSurface;
    }

    public int cardHover() {
        return cardHover;
    }

    public void setCardHover(int cardHover) {
        this.cardHover = cardHover;
    }

    public int textPrimary() {
        return textPrimary;
    }

    public int textSecondary() {
        return textSecondary;
    }

    public int textMuted() {
        return textMuted;
    }

    public int borderHairline() {
        return borderHairline;
    }

    public boolean isLight() {
        return light;
    }

    public boolean isCustom() {
        return custom;
    }
}
