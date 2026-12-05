package aquamarine.aquamarine2.client;

/** Curated, solid accents; palettes deliberately avoid gradients. */
public final class Palette {
    public static final String[] NAMES = {"Aquamarine", "Glacier", "Lagoon", "Arctic", "Pacific", "Cobalt", "Denim", "Sapphire", "Nightfall", "Iris", "Lavender", "Lilac", "Orchid", "Plum", "Violet", "Rose", "Blush", "Coral", "Flamingo", "Cherry", "Garnet", "Brick", "Ember", "Terracotta", "Copper", "Amber", "Honey", "Sand", "Lemon", "Olive", "Moss", "Fern", "Forest", "Sage", "Mint", "Jade", "Emerald", "Pine", "Teal", "Petrol", "Steel", "Slate", "Silver", "Pearl", "Ivory", "Clay", "Taupe", "Cocoa", "Berry", "Ink"};
    private static final int[] COLORS = {0x7ED8D1,0xA7DDE8,0x6DC4C7,0xB8DCE8,0x62B9D9,0x719BE3,0x7796BD,0x789BEA,0x8494CE,0xA3A7E7,0xB8A5DF,0xC4AAD6,0xD0A0D4,0xAD83B4,0xA18DE0,0xD5A3B3,0xE4B4BA,0xE6A099,0xD989A2,0xCA7689,0xC47C87,0xC28278,0xD89579,0xCB987D,0xC89478,0xD8B273,0xDEBF7E,0xCDBA96,0xD5CE83,0xA7AA74,0x91A27B,0x8DB38A,0x79A58F,0xA2BEA6,0xA3D4BF,0x80BEA5,0x78C9A3,0x79A79B,0x77BDB7,0x78A9AF,0x98B1BB,0xA0ACB8,0xC0C9CD,0xDFE0DC,0xE2DCCF,0xBDA89F,0xB7ABA2,0xAD968E,0xBD91AB,0x9EA8C1};
    public static int accent() { return COLORS[Math.max(0, Math.min(COLORS.length - 1, ClientConfig.INSTANCE.theme))]; }
    public static int color(int index) { return COLORS[index]; }
    private Palette() {}
}
