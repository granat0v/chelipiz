package aquamarine.aquamarine2.client.theme;

import aquamarine.aquamarine2.client.util.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Themes {
    private static final List<Theme> ALL = new ArrayList<>();

    static {
        // Signature & Deep Dark
        add("aquamarine", "Aquamarine", "Neon", "#0B1117", "#111A24", "#172330", "#7FE7DC", "#4BA89E", true);
        add("abyss", "Abyss", "Dark", "#090C12", "#0F141E", "#161D2B", "#5E9EFF", "#3B6ECC", true);
        add("obsidian", "Obsidian", "Dark", "#0C0C0F", "#141419", "#1D1D24", "#A78BFA", "#7C3AED", true);
        add("graphite", "Graphite", "Minimal", "#111315", "#181B1E", "#212529", "#94A3B8", "#64748B", true);
        add("onyx", "Onyx", "Minimal", "#0A0A0B", "#121214", "#1A1A1E", "#E2E8F0", "#94A3B8", true);
        add("midnight", "Midnight", "Dark", "#0B0E17", "#121726", "#1A2136", "#60A5FA", "#3B82F6", true);
        add("slate", "Slate", "Minimal", "#0F172A", "#1E293B", "#283548", "#38BDF8", "#0EA5E9", true);
        add("eclipse", "Eclipse", "Dark", "#0D0B12", "#15121D", "#1E1A29", "#C084FC", "#9333EA", true);
        add("carbon", "Carbon", "Minimal", "#0E0F10", "#16181A", "#1F2225", "#22D3EE", "#0891B2", true);
        add("nordic", "Nordic", "Dark", "#191D24", "#222831", "#2B333E", "#88C0D0", "#5E81AC", true);

        // Neon & Luminous Accents
        add("crimson", "Crimson", "Neon", "#120A0C", "#1B1013", "#25161B", "#F43F5E", "#BE123C", true);
        add("sakura_night", "Sakura Night", "Neon", "#120D11", "#1B141A", "#251C24", "#F472B6", "#DB2777", true);
        add("emerald", "Emerald", "Neon", "#09120E", "#101E17", "#172A21", "#34D399", "#059669", true);
        add("jade", "Jade", "Dark", "#0A1311", "#11201C", "#182D28", "#2DD4BF", "#0D9488", true);
        add("amber", "Amber", "Neon", "#131009", "#1D180F", "#282115", "#FBBF24", "#D97706", true);
        add("ember", "Ember", "Neon", "#130C09", "#1E130F", "#291B15", "#FB923C", "#EA580C", true);
        add("violet", "Violet", "Neon", "#0F0B16", "#171122", "#201830", "#8B5CF6", "#6D28D9", true);
        add("indigo", "Indigo", "Dark", "#0B0D18", "#121627", "#191F36", "#818CF8", "#4F46E5", true);
        add("cobalt", "Cobalt", "Dark", "#090F1A", "#10192B", "#17233C", "#3B82F6", "#1D4ED8", true);
        add("glacier", "Glacier", "Neon", "#0A1116", "#111C24", "#182732", "#67E8F9", "#06B6D4", true);

        // Atmospheric & Natural
        add("arctic_dark", "Arctic Dark", "Dark", "#0D1317", "#141E24", "#1C2931", "#BAE6FD", "#7DD3FC", true);
        add("pine", "Pine", "Dark", "#0B120E", "#121D17", "#192820", "#4ADE80", "#16A34A", true);
        add("moss", "Moss", "Dark", "#0E120C", "#161C13", "#1E261A", "#A3E635", "#65A30D", true);
        add("sandstone_dark", "Dune", "Dark", "#13110E", "#1C1915", "#26221C", "#EAB308", "#CA8A04", true);
        add("copper", "Copper", "Dark", "#130E0B", "#1D1511", "#271D17", "#F97316", "#C2410C", true);
        add("rosewood", "Rosewood", "Dark", "#130B0E", "#1D1216", "#27181E", "#FB7185", "#E11D48", true);
        add("plum", "Plum", "Dark", "#120B13", "#1B111D", "#251828", "#E879F9", "#C026D3", true);
        add("orchid", "Orchid", "Neon", "#110C14", "#1A131F", "#231A2A", "#D946EF", "#A21CAF", true);
        add("lagoon", "Lagoon", "Neon", "#081214", "#0E1D21", "#15292E", "#14B8A6", "#0F766E", true);
        add("oceanic", "Oceanic", "Dark", "#091118", "#0F1B26", "#162635", "#0EA5E9", "#0369A1", true);

        // Curated Designer Palettes
        add("storm", "Storm", "Dark", "#101218", "#171A23", "#202430", "#93C5FD", "#60A5FA", true);
        add("ash", "Ash", "Minimal", "#121213", "#1A1A1C", "#232326", "#A1A1AA", "#71717A", true);
        add("espresso", "Espresso", "Dark", "#120F0D", "#1B1613", "#241E1A", "#D6BFA9", "#A88B70", true);
        add("matcha", "Matcha", "Pastel", "#0E120E", "#151B15", "#1D251D", "#86EFAC", "#4ADE80", true);
        add("lavender_night", "Lavender", "Pastel", "#100E16", "#181521", "#211D2D", "#C4B5FD", "#A78BFA", true);
        add("periwinkle", "Periwinkle", "Pastel", "#0E1018", "#151824", "#1D2131", "#A5B4FC", "#818CF8", true);
        add("mint", "Mint", "Pastel", "#0A1310", "#111E1A", "#182A24", "#6EE7B7", "#34D399", true);
        add("coral", "Coral", "Neon", "#130D0C", "#1D1412", "#271B19", "#FDA4AF", "#FB7185", true);
        add("peach_night", "Peach", "Pastel", "#130F0C", "#1D1712", "#271F19", "#FDBA74", "#FB923C", true);
        add("aurora", "Aurora", "Neon", "#091114", "#0F1C20", "#16272C", "#4ADE80", "#22D3EE", true);

        // High-Tech & Monochrome
        add("nebula", "Nebula", "Neon", "#0D0A16", "#151022", "#1E1730", "#F472B6", "#818CF8", true);
        add("horizon", "Horizon", "Neon", "#0E0D14", "#16141F", "#1F1C2B", "#FB923C", "#F43F5E", true);
        add("frost", "Frost", "Pastel", "#0D1216", "#141C22", "#1C262E", "#E0F2FE", "#7DD3FC", true);
        add("titanium", "Titanium", "Minimal", "#111214", "#181A1D", "#202327", "#CBD5E1", "#94A3B8", true);
        add("monochrome", "Monochrome", "Minimal", "#0B0B0B", "#141414", "#1E1E1E", "#FFFFFF", "#A3A3A3", true);
        add("cyber_ice", "Cyber Ice", "Neon", "#080E14", "#0E1720", "#14202C", "#00F0FF", "#0088FF", true);

        // Clean Light Themes
        add("alabaster", "Alabaster", "Light", "#F4F6F8", "#EAECEF", "#E0E4E8", "#0EA5E9", "#0284C7", false);
        add("porcelain", "Porcelain", "Light", "#F7F6F4", "#ECEAE6", "#E2DFDA", "#0D9488", "#0F766E", false);
        add("pearl", "Pearl", "Light", "#F5F5F7", "#EBEBEF", "#E0E0E6", "#6366F1", "#4F46E5", false);
        add("snow", "Snow", "Light", "#F8FAFC", "#F1F5F9", "#E2E8F0", "#3B82F6", "#2563EB", false);
        add("ivory_sage", "Ivory Sage", "Light", "#F4F6F3", "#E9EDE7", "#DDE3DA", "#16A34A", "#15803D", false);
        add("blossom", "Blossom", "Light", "#F9F4F6", "#F1E8EC", "#E7DAE0", "#EC4899", "#DB2777", false);
    }

    private static void add(String id, String name, String group, String bgHex, String bg2Hex, String surfHex,
                            String accHex, String acc2Hex, boolean dark) {
        int bg = parse(bgHex);
        int bg2 = parse(bg2Hex);
        int surf = parse(surfHex);
        int acc = parse(accHex);
        int acc2 = parse(acc2Hex);
        int border = dark ? Color.rgba(255, 255, 255, 22) : Color.rgba(15, 23, 42, 24);
        int text = dark ? 0xFFEFF4FA : 0xFF141821;
        int text2 = dark ? Color.rgba(182, 194, 212, 200) : Color.rgba(71, 85, 105, 210);
        ALL.add(new Theme(id, name, group, bg, bg2, surf, border, text, text2, acc, acc2, acc, acc2, dark, false));
    }

    public static int parse(String hex) {
        String s = hex.startsWith("#") ? hex.substring(1) : hex;
        if (s.length() == 8) {
            return (int) Long.parseLong(s, 16);
        }
        return 0xFF000000 | Integer.parseInt(s, 16);
    }

    public static List<Theme> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static Theme byId(String id) {
        for (Theme t : ALL) {
            if (t.id.equalsIgnoreCase(id)) return t;
        }
        return ALL.get(0);
    }
}
