package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.ColorUtil;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Manages 52 handcrafted designer themes across 7 material families plus unlimited user-created custom themes.
 */
public final class ThemeManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private final List<ClientTheme> builtInThemes = new ArrayList<>();
    private final List<ClientTheme> customThemes = new ArrayList<>();
    private final VisualStyleSettings style = new VisualStyleSettings();
    private ClientTheme activeTheme;

    public ThemeManager() {
        registerBuiltInThemes();
        this.activeTheme = builtInThemes.getFirst();
    }

    private void registerBuiltInThemes() {
        builtInThemes.clear();

        // === 1. AQUAMARINE SIGNATURE (8) ===
        addDark("aqua_classic", "Aquamarine Classic", "Aquamarine Classic", ClientTheme.Group.AQUAMARINE,
                0xFF3ED6C4, 0xFF84F2E3, 0x0D1418, 0x070D10, 0x131D22);
        addDark("beryl_tide", "Берилловый прилив", "Beryl Tide", ClientTheme.Group.AQUAMARINE,
                0xFF2EC4B6, 0xFF6CE5D8, 0x0E1619, 0x080E11, 0x152024);
        addDark("abyssal_trench", "Марианская бездна", "Abyssal Trench", ClientTheme.Group.AQUAMARINE,
                0xFF29B6F6, 0xFF4DD0E1, 0x0A1017, 0x060A0F, 0x101923);
        addDark("lagoon_glass", "Лагуна", "Lagoon Glass", ClientTheme.Group.AQUAMARINE,
                0xFF34D1BF, 0xFF56B4E9, 0x0E171B, 0x091013, 0x152228);
        addDark("rime_crystal", "Кристалл инея", "Rime Crystal", ClientTheme.Group.AQUAMARINE,
                0xFF7CE8E2, 0xFFB8F3F0, 0x101519, 0x0A0E11, 0x171E24);
        addDark("pelagic_mist", "Пелагический туман", "Pelagic Mist", ClientTheme.Group.AQUAMARINE,
                0xFF4FB3A9, 0xFF8CD3CB, 0x12181A, 0x0B1012, 0x192124);
        addDark("aegean_dusk", "Эгейские сумерки", "Aegean Dusk", ClientTheme.Group.AQUAMARINE,
                0xFF3A9AD9, 0xFF4ECDC4, 0x0D131C, 0x080C13, 0x141D2A);
        addDark("siren_reef", "Коралловый риф", "Siren Reef", ClientTheme.Group.AQUAMARINE,
                0xFF36CFC9, 0xFFFF8E72, 0x101618, 0x0A0E10, 0x172023);

        // === 2. OBSIDIAN & STUDIO DARK (8) ===
        addDark("obsidian_graphite", "Обсидиан", "Obsidian Graphite", ClientTheme.Group.OBSIDIAN,
                0xFF6BA4FF, 0xFF9EC5FF, 0x111215, 0x0A0B0D, 0x181A1E);
        addDark("night_instrument", "Ночной прибор", "Night Instrument", ClientTheme.Group.OBSIDIAN,
                0xFF4C8BF5, 0xFF73B2FF, 0x0E1014, 0x080A0D, 0x15181F);
        addDark("carbon_cobalt", "Карбон и кобальт", "Carbon Cobalt", ClientTheme.Group.OBSIDIAN,
                0xFF3B76F6, 0xFF6098FF, 0x101114, 0x090A0C, 0x17191E);
        addDark("titanium_ash", "Титановый пепел", "Titanium Ash", ClientTheme.Group.OBSIDIAN,
                0xFF98A6B8, 0xFFC5D0DE, 0x141619, 0x0D0E11, 0x1C1F23);
        addDark("eclipse_slate", "Затмение", "Eclipse Slate", ClientTheme.Group.OBSIDIAN,
                0xFF7B8CDE, 0xFFA5B4FC, 0x11131A, 0x0A0B10, 0x181B24);
        addDark("onyx_emerald", "Оникс и изумруд", "Onyx Emerald", ClientTheme.Group.OBSIDIAN,
                0xFF28C780, 0xFF6EE7B7, 0x0D100F, 0x070908, 0x141917);
        addDark("tungsten_amber", "Вольфрам", "Tungsten Amber", ClientTheme.Group.OBSIDIAN,
                0xFFF5A623, 0xFFFCD34D, 0x131210, 0x0B0A09, 0x1B1916);
        addDark("shadow_crimson", "Тёмный кармин", "Shadow Crimson", ClientTheme.Group.OBSIDIAN,
                0xFFE55353, 0xFFF88379, 0x141011, 0x0C090A, 0x1D1618);

        // === 3. OCEAN, ARCTIC & NORTH (8) ===
        addDark("nordic_fjord", "Норвежский фьорд", "Nordic Fjord", ClientTheme.Group.ARCTIC,
                0xFF88C0D0, 0xFF81A1C1, 0x141820, 0x0D1016, 0x1C222D);
        addDark("boreal_pine", "Северное сияние", "Boreal Aurora", ClientTheme.Group.ARCTIC,
                0xFF48D1A0, 0xFF64B5F6, 0x0E1519, 0x080D10, 0x152026);
        addDark("glacier_drift", "Ледник", "Glacier Drift", ClientTheme.Group.ARCTIC,
                0xFF67C6E3, 0xFFB5EAEA, 0x0F151C, 0x090D12, 0x161F28);
        addDark("polar_horizon", "Полярный горизонт", "Polar Horizon", ClientTheme.Group.ARCTIC,
                0xFF5C9CE6, 0xFF9AC5F4, 0x10151E, 0x0A0D14, 0x171E2B);
        addDark("white_sea", "Белое море", "White Sea", ClientTheme.Group.ARCTIC,
                0xFF74B3CE, 0xFFB8D8E3, 0x12171B, 0x0B0E11, 0x1A2126);
        addDark("subzero", "Абсолютный ноль", "Subzero", ClientTheme.Group.ARCTIC,
                0xFF38BDF8, 0xFFBAE6FD, 0x0B1016, 0x06090D, 0x121922);
        addDark("storm_watch", "Штормовой фронт", "Storm Watch", ClientTheme.Group.ARCTIC,
                0xFF6488EA, 0xFF9BB1FF, 0x12151C, 0x0B0D12, 0x1A1E28);
        addDark("karelia_night", "Ночь Карелии", "Karelia Night", ClientTheme.Group.ARCTIC,
                0xFF52A89C, 0xFF7CA5C4, 0x101517, 0x090D0E, 0x171F22);

        // === 4. BOTANICAL & MINERALS (8) ===
        addDark("malachite", "Уральский малахит", "Malachite", ClientTheme.Group.BOTANICAL,
                0xFF1FC77E, 0xFF6CE0AD, 0x0C1511, 0x070D0A, 0x13201A);
        addDark("taiga_moss", "Таёжный мох", "Taiga Moss", ClientTheme.Group.BOTANICAL,
                0xFF74B465, 0xFFA7D49B, 0x121611, 0x0B0E0A, 0x191F18);
        addDark("jadeite", "Императорский нефрит", "Jadeite", ClientTheme.Group.BOTANICAL,
                0xFF3EB489, 0xFF88D8B0, 0x0F1613, 0x090E0C, 0x16201C);
        addDark("cypress_fog", "Кипарис в тумане", "Cypress Fog", ClientTheme.Group.BOTANICAL,
                0xFF68A691, 0xFFA3C9BC, 0x121715, 0x0B0E0D, 0x1A211E);
        addDark("matcha_stone", "Матча и базальт", "Matcha Stone", ClientTheme.Group.BOTANICAL,
                0xFF8CC054, 0xFFBCE08A, 0x141612, 0x0C0E0B, 0x1C1F19);
        addDark("alpine_lichen", "Альпийский камень", "Alpine Lichen", ClientTheme.Group.BOTANICAL,
                0xFF5BB98C, 0xFF9AD9BA, 0x111615, 0x0A0E0D, 0x181F1E);
        addDark("verdigris", "Патина бронзы", "Verdigris", ClientTheme.Group.BOTANICAL,
                0xFF43B3AE, 0xFF8CD1CE, 0x141615, 0x0C0E0D, 0x1D201F);
        addDark("fern_canopy", "Папоротник", "Fern Canopy", ClientTheme.Group.BOTANICAL,
                0xFF4CAF72, 0xFF85D1A0, 0x0E1510, 0x080D09, 0x152018);

        // === 5. WARM, EMBER & MINERAL EARTH (8) ===
        addDark("baltic_amber", "Балтийский янтарь", "Baltic Amber", ClientTheme.Group.EMBER,
                0xFFF59E0B, 0xFFFBBF24, 0x16130F, 0x0E0B08, 0x201B15);
        addDark("burnished_copper", "Кованая медь", "Burnished Copper", ClientTheme.Group.EMBER,
                0xFFE07A5F, 0xFFF2AE72, 0x171210, 0x0E0B09, 0x211A17);
        addDark("terracotta_clay", "Терракота", "Terracotta Clay", ClientTheme.Group.EMBER,
                0xFFD96B43, 0xFFF09D7C, 0x171211, 0x0F0B0A, 0x221A18);
        addDark("saffron_ink", "Шафран и эспрессо", "Saffron Ink", ClientTheme.Group.EMBER,
                0xFFEAB308, 0xFFFDE047, 0x151310, 0x0D0C09, 0x1E1B16);
        addDark("cinnabar", "Киноварь", "Cinnabar", ClientTheme.Group.EMBER,
                0xFFEA4C46, 0xFFFF8A75, 0x151010, 0x0D0909, 0x1F1717);
        addDark("desert_dusk", "Песчаный закат", "Desert Dusk", ClientTheme.Group.EMBER,
                0xFFF48C72, 0xFFF9C784, 0x171314, 0x0E0B0C, 0x211B1C);
        addDark("rosewood", "Палисандр", "Rosewood", ClientTheme.Group.EMBER,
                0xFFD9778F, 0xFFF2A6B8, 0x171214, 0x0E0A0C, 0x21191D);
        addDark("champagne_brass", "Латунь", "Champagne Brass", ClientTheme.Group.EMBER,
                0xFFD4AF6A, 0xFFEED29A, 0x141311, 0x0C0B0A, 0x1D1B18);

        // === 6. MONOCHROME & ARCHITECTURAL (6) ===
        addDark("pure_mono", "Чистый монохром", "Pure Monochrome", ClientTheme.Group.MONOCHROME,
                0xFFE6E8EC, 0xFFA2A8B4, 0x111214, 0x0A0B0C, 0x18191C);
        addDark("silver_halide", "Серебряная плёнка", "Silver Halide", ClientTheme.Group.MONOCHROME,
                0xFFC8D0DA, 0xFF8E99A8, 0x131416, 0x0B0C0E, 0x1B1D20);
        addDark("warm_chalk", "Тёплый мел", "Warm Chalk", ClientTheme.Group.MONOCHROME,
                0xFFEBE5D9, 0xFFBDB4A5, 0x151412, 0x0D0C0B, 0x1E1C19);
        addDark("blueprint", "Чертёж", "Blueprint", ClientTheme.Group.MONOCHROME,
                0xFF8ECAE6, 0xFFE0F4FF, 0x0B1524, 0x070E18, 0x112036);
        addDark("phosphor_p1", "Осциллограф P1", "Phosphor P1", ClientTheme.Group.MONOCHROME,
                0xFF4AF683, 0xFF98F9B8, 0x0B100D, 0x060A08, 0x111914);
        addDark("phosphor_amber", "Терминал Янтарь", "Phosphor Amber", ClientTheme.Group.MONOCHROME,
                0xFFFFB000, 0xFFFFD166, 0x110E09, 0x0A0805, 0x19150E);

        // === 7. LIGHT FROSTED GLASS (6) ===
        addLight("frosted_alabaster", "Матовый алебастр", "Frosted Alabaster", ClientTheme.Group.LIGHT,
                0xFF0E9F8E, 0xFF22B8A6, 0xEEF3F5, 0xDCE6EA, 0xF7FAFB);
        addLight("porcelain_cobalt", "Фарфор и кобальт", "Porcelain Cobalt", ClientTheme.Group.LIGHT,
                0xFF2563EB, 0xFF4F86F7, 0xEFF2F7, 0xDFE5EF, 0xF8FAFD);
        addLight("morning_mist", "Утренний туман", "Morning Mist", ClientTheme.Group.LIGHT,
                0xFF32789A, 0xFF5BA4C7, 0xEBF1F4, 0xDAE4E9, 0xF5F9FB);
        addLight("warm_paper", "Тёплая бумага", "Warm Paper", ClientTheme.Group.LIGHT,
                0xFFC25934, 0xFFE07A55, 0xF4EFE7, 0xE6DECF, 0xFAF7F2);
        addLight("glacial_pearl", "Жемчужный лёд", "Glacial Pearl", ClientTheme.Group.LIGHT,
                0xFF0284C7, 0xFF38BDF8, 0xEDF4F8, 0xDCE8F0, 0xF7FBFE);
        addLight("sage_linen", "Шалфей и лён", "Sage Linen", ClientTheme.Group.LIGHT,
                0xFF2E7D5B, 0xFF4CA980, 0xEEF2EE, 0xDEE6DF, 0xF7FAF7);
    }

    private void addDark(
            String id, String ru, String en, ClientTheme.Group group,
            int accent1, int accent2, int surfaceHex, int headerHex, int cardHex
    ) {
        int surf = 0xFF000000 | (surfaceHex & 0xFFFFFF);
        int head = 0xFF000000 | (headerHex & 0xFFFFFF);
        int card = 0xFF000000 | (cardHex & 0xFFFFFF);
        int hover = ColorUtil.brighten(card, 0.055f);
        builtInThemes.add(new ClientTheme(
                id, ru, en, group,
                accent1, accent2,
                surf, head, card, hover,
                ColorUtil.rgb(241, 244, 248),
                ColorUtil.rgb(166, 175, 186),
                ColorUtil.rgb(112, 121, 133),
                ColorUtil.argb(28, 255, 255, 255),
                false, false
        ));
    }

    private void addLight(
            String id, String ru, String en, ClientTheme.Group group,
            int accent1, int accent2, int surfaceHex, int headerHex, int cardHex
    ) {
        int surf = 0xFF000000 | (surfaceHex & 0xFFFFFF);
        int head = 0xFF000000 | (headerHex & 0xFFFFFF);
        int card = 0xFF000000 | (cardHex & 0xFFFFFF);
        int hover = ColorUtil.darken(card, 0.035f);
        builtInThemes.add(new ClientTheme(
                id, ru, en, group,
                accent1, accent2,
                surf, head, card, hover,
                ColorUtil.rgb(19, 25, 32),
                ColorUtil.rgb(74, 85, 98),
                ColorUtil.rgb(122, 132, 145),
                ColorUtil.argb(32, 15, 23, 32),
                true, false
        ));
    }

    public List<ClientTheme> getAllThemes() {
        List<ClientTheme> all = new ArrayList<>(builtInThemes.size() + customThemes.size());
        all.addAll(builtInThemes);
        all.addAll(customThemes);
        return all;
    }

    public List<ClientTheme> byGroup(ClientTheme.Group group) {
        if (group == null) {
            return getAllThemes();
        }
        List<ClientTheme> out = new ArrayList<>();
        for (ClientTheme t : getAllThemes()) {
            if (t.group() == group) {
                out.add(t);
            }
        }
        return out;
    }

    public void saveCustomTheme(ClientTheme theme) {
        if (theme == null) return;
        customThemes.removeIf(t -> t.id().equals(theme.id()));
        customThemes.add(theme);
        activeTheme = theme;
        saveCustomThemes();
    }

    public List<ClientTheme> getBuiltInThemes() {
        return Collections.unmodifiableList(builtInThemes);
    }

    public List<ClientTheme> getCustomThemes() {
        return Collections.unmodifiableList(customThemes);
    }

    public ClientTheme getActiveTheme() {
        return activeTheme;
    }

    public void setActiveTheme(ClientTheme theme) {
        if (theme != null) {
            this.activeTheme = theme;
        }
    }

    public void setActiveThemeById(String id) {
        if (id == null) {
            return;
        }
        for (ClientTheme t : getAllThemes()) {
            if (t.id().equals(id)) {
                this.activeTheme = t;
                return;
            }
        }
    }

    public VisualStyleSettings style() {
        return style;
    }

    public ClientTheme createCustomFromActive(String name) {
        String cleanName = (name == null || name.isBlank())
                ? ("Custom " + (customThemes.size() + 1))
                : name.trim();
        String id = "custom_" + System.currentTimeMillis() + "_" + customThemes.size();
        ClientTheme copy = activeTheme.copyAsCustom(id, cleanName);
        customThemes.add(copy);
        activeTheme = copy;
        saveCustomThemes();
        return copy;
    }

    public void deleteCustomTheme(ClientTheme theme) {
        if (theme == null || !theme.isCustom()) {
            return;
        }
        customThemes.remove(theme);
        if (activeTheme == theme) {
            activeTheme = builtInThemes.getFirst();
        }
        saveCustomThemes();
    }

    private static Path customThemesFile() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2").resolve("custom_themes.json");
    }

    public void saveCustomThemes() {
        try {
            Path file = customThemesFile();
            Files.createDirectories(file.getParent());
            JsonArray arr = new JsonArray();
            for (ClientTheme t : customThemes) {
                JsonObject o = new JsonObject();
                o.addProperty("id", t.id());
                o.addProperty("name", t.nameRu());
                o.addProperty("accent1", t.accent1());
                o.addProperty("accent2", t.accent2());
                o.addProperty("surfaceBase", t.surfaceBase());
                o.addProperty("headerTone", t.headerTone());
                o.addProperty("cardSurface", t.cardSurface());
                o.addProperty("cardHover", t.cardHover());
                o.addProperty("light", t.isLight());
                arr.add(o);
            }
            Files.writeString(file, GSON.toJson(arr), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public void loadCustomThemes() {
        Path file = customThemesFile();
        if (!Files.exists(file)) {
            return;
        }
        try {
            String raw = Files.readString(file, StandardCharsets.UTF_8);
            JsonArray arr = GSON.fromJson(raw, JsonArray.class);
            customThemes.clear();
            if (arr != null) {
                for (JsonElement el : arr) {
                    if (!el.isJsonObject()) continue;
                    JsonObject o = el.getAsJsonObject();
                    boolean light = o.has("light") && o.get("light").getAsBoolean();
                    ClientTheme t = new ClientTheme(
                            o.get("id").getAsString(),
                            o.get("name").getAsString(),
                            o.get("name").getAsString(),
                            ClientTheme.Group.CUSTOM,
                            o.get("accent1").getAsInt(),
                            o.get("accent2").getAsInt(),
                            o.get("surfaceBase").getAsInt(),
                            o.get("headerTone").getAsInt(),
                            o.get("cardSurface").getAsInt(),
                            o.get("cardHover").getAsInt(),
                            light ? ColorUtil.rgb(19, 25, 32) : ColorUtil.rgb(241, 244, 248),
                            light ? ColorUtil.rgb(74, 85, 98) : ColorUtil.rgb(166, 175, 186),
                            light ? ColorUtil.rgb(122, 132, 145) : ColorUtil.rgb(112, 121, 133),
                            light ? ColorUtil.argb(32, 15, 23, 32) : ColorUtil.argb(28, 255, 255, 255),
                            light,
                            true
                    );
                    customThemes.add(t);
                }
            }
        } catch (Exception ignored) {
        }
    }
}
