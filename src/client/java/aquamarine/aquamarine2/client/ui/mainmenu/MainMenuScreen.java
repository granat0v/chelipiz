package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.account.AccountManager;
import aquamarine.aquamarine2.client.account.SkinFaces;
import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.module.impl.Sounds;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Aquamarine's title screen, drawn through the client's Canvas and its night-garden backdrop. The intro is played
 * once per client session; all vanilla destinations remain their original screens and are painted by MenuChrome.
 */
public final class MainMenuScreen extends Screen implements UiLayer {
    static final int INK = 0xFFF4F7FC;
    static final int INK_DIM = 0xB8DCE6F2;
    static final int INK_FAINT = 0x76DCE6F2;
    static final int ERROR = 0xFFF28A91;

    private static final float INTRO_END = 4.35f;
    private static final float MENU_START = 3.72f;
    private static final float ITEM_H = 36f;
    private static final float ITEM_GAP = 7f;
    private static final float ROW_H = 37f;
    private static final int ROWS_SHOWN = 5;

    // Same normalized anchors as menu_scene.fsh. These are the larger flowers at the edge of the path.
    private static final float[][] FLOWERS = {
            {0.43f, 0.75f, 0.135f},
            {0.88f, 0.76f, 0.19f},
            {0.77f, 0.46f, 0.105f},
            {0.95f, 0.43f, 0.086f},
            {0.42f, 0.48f, 0.083f}
    };

    private static final String[] ASCII_FLOWER = {
            "          .-====-.          ",
            "       .-'  \\  /  '-.       ",
            "     .'  .--.||.--.  '.     ",
            "    / .-'  _ ** _  '-. \\    ",
            "   |--*  .'  @@  '.  *--|   ",
            "    \\ '-*   @@@   *-' /    ",
            "     '.  '-. || .-'  .'     ",
            "       '-.   ||   .-'       ",
            "           \\ || /          ",
            "            \\||/           ",
            "             ||             ",
            "             ||             ",
            "            /  \\            "
    };

    private static boolean introPlayed;

    private static final class Item {
        final String label;
        final int icon;
        final Runnable action;
        final Text disabled;
        final Anim hover = new Anim(0f, 14f);
        float x;
        float y;
        float w;
        float h = ITEM_H;

        Item(String label, int icon, Runnable action, Text disabled) {
            this.label = label;
            this.icon = icon;
            this.action = action;
            this.disabled = disabled;
        }
    }

    private final List<Item> items = new ArrayList<>();
    private final boolean intro;
    private float age;
    private long lastNanos;
    private float sw = 960f;
    private float sh = 540f;
    private float mouseX = -1000f;
    private float mouseY = -1000f;
    private float lookX;
    private float lookY;
    private int hovered = -1;
    private int focused = -1;
    private int hoveredFlower = -1;
    private Cursor cursor = StandardCursors.ARROW;

    // Account manager overlay.
    private boolean accountsOpen;
    private final Anim accounts = new Anim(0f, 8f);
    private final Anim accountScroll = new Anim(0f, 14f);
    private final Anim[] accountHover = new Anim[64];
    private final StringBuilder nickname = new StringBuilder();
    private boolean fieldFocused;
    private float caret;
    private float shake;
    private String accountError;
    private float accountX;
    private float accountY;
    private float accountW;
    private float accountH;
    private float listTop;
    private float fieldY;
    private float closeX;
    private float closeY;
    private int accountScrollRows;

    // Account chip and credits hit regions.
    private float chipX;
    private float chipY;
    private float chipW;
    private float creditsX;
    private float creditsW;

    // A flower click produces a short expanding glow at that flower.
    private int pulseFlower = -1;
    private float pulseAge = 10f;
    private int noteSequence;

    public MainMenuScreen() {
        super(Text.translatable("narrator.screen.title"));
        intro = !introPlayed;
        introPlayed = true;
        lastNanos = System.nanoTime();
        for (int i = 0; i < accountHover.length; i++) {
            accountHover[i] = new Anim(0f, 14f);
        }
    }

    // ------------------------------------------------------------------ screen setup

    @Override
    protected void init() {
        items.clear();
        Text blocked = multiplayerDisabledText();
        items.add(new Item(Text.translatable("menu.singleplayer").getString(), Icons.CUBE,
                () -> client.setScreen(new SelectWorldScreen(this)), null));
        items.add(new Item(Text.translatable("menu.multiplayer").getString(), Icons.SERVER, () -> {
            Screen next = client.options.skipMultiplayerWarning
                    ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this);
            client.setScreen(next);
        }, blocked));
        if (FabricLoader.getInstance().isModLoaded("modmenu")) {
            items.add(new Item(Lang.t("Mods"), Icons.LAYERS, () -> {
                Screen screen = modsScreen();
                if (screen != null) {
                    client.setScreen(screen);
                }
            }, null));
        }
        items.add(new Item(Text.translatable("menu.options").getString(), Icons.SETTINGS,
                () -> client.setScreen(new OptionsScreen(this, client.options)), null));
        items.add(new Item(Text.translatable("menu.quit").getString(), Icons.POWER,
                () -> client.scheduleStop(), null));
        if (focused >= items.size()) {
            focused = -1;
        }
    }

    private Text multiplayerDisabledText() {
        if (client.isMultiplayerEnabled()) {
            return null;
        }
        if (client.isUsernameBanned()) {
            return Text.translatable("title.multiplayer.disabled.banned.name");
        }
        var ban = client.getMultiplayerBanDetails();
        if (ban != null) {
            return ban.expires() != null ? Text.translatable("title.multiplayer.disabled.banned.temporary")
                    : Text.translatable("title.multiplayer.disabled.banned.permanent");
        }
        return Text.translatable("title.multiplayer.disabled");
    }

    private Screen modsScreen() {
        try {
            Class<?> type = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
            return (Screen) type.getConstructor(Screen.class).newInstance(this);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            return null;
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // Keep widgets that other mods attach to the vanilla title screen functional.
        super.render(context, mouseX, mouseY, deltaTicks);
        context.setCursor(cursor);
    }

    // ------------------------------------------------------------------ garden backdrop

    /** Drawn under the vanilla GUI by MenuBackdrop, including when the ClickGui is opened from this screen. */
    void renderScene(boolean interactive) {
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        if (MenuBackdrop.splashCovers()) {
            return;
        }
        age += dt;
        pulseAge = Math.min(10f, pulseAge + dt);

        MinecraftClient mc = MinecraftClient.getInstance();
        Window window = mc.getWindow();
        float scale = AquaRenderer.scaleNow();
        sw = window.getFramebufferWidth() / scale;
        sh = window.getFramebufferHeight() / scale;
        float mx = (float) (mc.mouse.getX() * window.getFramebufferWidth() / Math.max(1, window.getWidth())) / scale;
        float my = (float) (mc.mouse.getY() * window.getFramebufferHeight() / Math.max(1, window.getHeight())) / scale;
        float tx = interactive ? Easing.clamp01(mx / Math.max(1f, sw)) * 2f - 1f : 0f;
        float ty = interactive ? 1f - Easing.clamp01(my / Math.max(1f, sh)) * 2f : 0f;
        float k = 1f - (float) Math.exp(-dt * 2.8f);
        lookX += (tx - lookX) * k;
        lookY += (ty - lookY) * k;

        hoveredFlower = interactive && !accountsOpen ? flowerAt(mx, my) : -1;
        MenuScene.Frame frame = new MenuScene.Frame();
        frame.scene = true;
        frame.introActive = intro && age < INTRO_END ? 1f : 0f;
        frame.introTime = age;
        frame.driftX = lookX * 0.025f;
        frame.driftY = lookY * 0.018f;
        frame.glow = 0.3f;
        frame.hoverFlower = hoveredFlower;
        frame.pulseFlower = pulseFlower;
        frame.pulseAge = pulseAge;
        MenuScene.render(frame);
    }

    private int flowerAt(float x, float y) {
        float nx = x / Math.max(1f, sw);
        float ny = y / Math.max(1f, sh);
        float aspect = sw / Math.max(1f, sh);
        for (int i = 0; i < FLOWERS.length; i++) {
            // Match the garden shader's aspect-correct plane and petal radius (about 0.52 of its flower size).
            float dx = (nx - FLOWERS[i][0]) * 2f * aspect;
            float dy = (ny - FLOWERS[i][1]) * 2f;
            float radius = FLOWERS[i][2] * 0.57f;
            if (dx * dx + dy * dy <= radius * radius) {
                return i;
            }
        }
        return -1;
    }

    // ------------------------------------------------------------------ custom UI

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        float scale = AquaRenderer.uiScale();
        sw = c.width() / scale;
        sh = c.height() / scale;
        mouseX = mx;
        mouseY = my;
        cursor = StandardCursors.ARROW;
        if (MenuBackdrop.splashCovers()) {
            return;
        }

        accounts.update(dt, accountsOpen ? 1f : 0f);
        accountScroll.update(dt);
        caret += dt;
        shake = Math.max(0f, shake - dt * 2.6f);

        if (intro && age < INTRO_END) {
            drawIntro(c, age);
            return;
        }

        float menuIn = intro ? Easing.outCubic(Easing.clamp01((age - MENU_START) / 0.85f)) : 1f;
        if (menuIn <= 0f) {
            return;
        }
        drawMenu(c, dt, menuIn, accounts.get() > 0.01f);
        float accountIn = Easing.inOutCubic(accounts.get());
        if (accountIn > 0.001f) {
            c.pushAlpha(accountIn);
            c.pushTranslate(0f, 12f * (1f - accountIn));
            drawAccounts(c, dt, accountIn > 0.65f);
            c.popTransform();
            c.popAlpha();
        }
    }

    private void drawIntro(Canvas c, float t) {
        float flowerAlpha = 1f - Easing.inOutCubic(Easing.clamp01((t - 0.95f) / 0.4f));
        if (flowerAlpha > 0.001f) {
            drawFallingPetals(c, t, flowerAlpha);
            c.pushAlpha(flowerAlpha);
            float fontSize = Math.max(11f, Math.min(15f, sh * 0.027f));
            float cell = Fonts.TEXT_BOLD.width("M", fontSize) + 0.8f;
            float lineH = fontSize * 1.25f;
            float firstY = sh * 0.5f - (ASCII_FLOWER.length - 1) * lineH * 0.5f;
            for (int row = 0; row < ASCII_FLOWER.length; row++) {
                String line = ASCII_FLOWER[row];
                float x = (sw - line.length() * cell) * 0.5f;
                for (int col = 0; col < line.length(); col++) {
                    char ch = line.charAt(col);
                    if (ch == ' ') {
                        continue;
                    }
                    float hue = (col * 0.035f + row * 0.043f + t * 0.12f) % 1f;
                    c.text(Fonts.TEXT_BOLD, String.valueOf(ch), x + col * cell, firstY + row * lineH,
                            fontSize, Colors.hsv(hue, 0.82f, 0.68f));
                }
            }
            c.popAlpha();
        }
        if (t > 3.25f) {
            float in = Easing.outCubic(Easing.clamp01((t - 3.35f) / 0.65f));
            float out = Easing.inOutCubic(Easing.clamp01((t - 5.7f) / 0.7f));
            drawWelcome(c, in * (1f - out), t);
        }
    }

    private void drawFallingPetals(Canvas c, float t, float alpha) {
        c.pushAlpha(alpha);
        for (int i = 0; i < 34; i++) {
            float seed = i * 0.6180339f;
            float phase = fract(seed + t * (0.12f + (i % 5) * 0.018f));
            float x = fract(seed * 2.73f + 0.13f) * sw + (float) Math.sin(t * 0.8f + i * 1.71f) * (12f + i % 21);
            float y = -18f + phase * (sh + 36f);
            float size = 5.5f + (i % 5) * 1.3f;
            float angle = t * (0.9f + (i % 3) * 0.27f) + seed * 6.28f;
            int color = Colors.hsv((seed + 0.08f) % 1f, 0.57f, 0.91f);
            c.icon(Icons.DROP, x, y, size, angle, color);
        }
        c.popAlpha();
    }

    private static float fract(float value) {
        return value - (float) Math.floor(value);
    }

    private void drawWelcome(Canvas c, float alpha, float time) {
        if (alpha <= 0.001f) {
            return;
        }
        String welcome = "Добро пожаловать в Aquamarine! :3";
        float size = Math.min(23f, Math.max(17f, sw * 0.023f));
        float width = Fonts.DISPLAY.width(welcome, size);
        float x = Math.max(18f, (sw - width) * 0.5f);
        float y = sh * 0.25f;
        c.pushAlpha(alpha);
        c.shadow(Shape.rect(x - 18f, y - 13f, width + 36f, 31f, 15f), 22f,
                Colors.withAlpha(0x8CCFFF, 60), false);
        c.beginGradientLoop(x, y, x + width, y, Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.55f), time * 0.12f);
        c.text(Fonts.DISPLAY, welcome, x, y, size, 0xFFF7FBFF);
        c.endGradient();
        float underline = Easing.outCubic(Easing.clamp01((time - 3.45f) / 1.1f));
        c.gradientH(Shape.rect(x, y + 15f, width * underline, 1.4f, 0.7f),
                Colors.withAlpha(Theme.accent, 80), Colors.withAlpha(Theme.ACCENT_2, 210));
        c.popAlpha();
    }

    private void drawMenu(Canvas c, float dt, float alpha, boolean accountOverlay) {
        float panelW = Math.min(330f, Math.max(278f, sw * 0.38f));
        float panelH = 52f + items.size() * (ITEM_H + ITEM_GAP) + 42f;
        float left = Math.max(22f, Math.min(sw * 0.075f, sw - panelW - 22f));
        float top = Math.max(34f, (sh - panelH) * 0.5f + 8f);
        float headerY = top + 32f;
        float rowsY = top + 72f;
        float in = alpha;

        c.pushAlpha(in * (accountOverlay ? 0.58f : 1f));
        Shape pane = Shape.rect(left - 14f, top - 15f, panelW, panelH, 20f);
        c.shadow(pane, 30f, 0x66020A19, true);
        c.backdrop(pane, 0xAA071321);
        c.fill(pane, 0x6E071321);
        c.stroke(pane, 1f, 0x2EFFFFFF);

        drawFlowerMark(c, left + 25f, headerY, 18f, age, Theme.accent, 0xFFFFF5C7, 1f);
        float brandX = left + 52f;
        float brandW = Fonts.BRAND.width("Aquamarine", 18f);
        c.beginGradientLoop(brandX, headerY, brandX + brandW, headerY,
                Colors.lerp(Theme.ACCENT_2, 0xFFFFFFFF, 0.32f), age * 0.09f);
        c.text(Fonts.BRAND, "Aquamarine", brandX, headerY, 18f, 0xFFEAF5FF);
        c.endGradient();
        c.text(Fonts.TEXT, "Игра начинается здесь", left + 52f, headerY + 18f, 9.5f, INK_FAINT);
        c.gradientH(Shape.rect(left + 16f, top + 52f, panelW - 46f, 1f, 0.5f),
                0x0038BCEB, Colors.withAlpha(Theme.accent, 120));

        hovered = -1;
        float labelSize = 13f;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            float itemIn = Easing.outCubic(Easing.clamp01((alpha - i * 0.055f) / 0.55f));
            item.x = left + 9f;
            item.y = rowsY + i * (ITEM_H + ITEM_GAP);
            item.w = panelW - 46f;
            item.h = ITEM_H;
            boolean over = itemIn > 0.5f && inside(item.x, item.y, item.w, item.h);
            if (over) {
                hovered = i;
            }
            float selected = item.hover.update(dt, i == hovered || i == focused ? 1f : 0f);
            Shape row = Shape.rect(item.x, item.y, item.w, item.h, 12f);
            int surface = Colors.lerp(0x100F2338, 0x3B17354B, selected);
            c.pushAlpha(itemIn);
            c.fill(row, surface);
            c.stroke(row, 1f, Colors.lerp(0x1EFFFFFF, Colors.withAlpha(Theme.accent, 165), selected));
            if (selected > 0.02f) {
                c.shadow(row, 12f, Colors.withAlpha(Theme.accent, (int) (25f * selected)), false);
                c.rect(item.x + 6f, item.y + 8f, 2.5f, item.h - 16f, 1.25f,
                        Colors.withAlpha(Theme.accent, selected));
            }
            boolean disabled = item.disabled != null;
            c.icon(item.icon, item.x + 21f, item.y + item.h * 0.5f, 14f,
                    disabled ? INK_FAINT : Colors.lerp(INK_DIM, Theme.accent, selected));
            c.text(Fonts.TEXT_BOLD, item.label, item.x + 41f, item.y + item.h * 0.5f + 0.5f,
                    labelSize, disabled ? INK_FAINT : Colors.lerp(INK_DIM, INK, selected));
            if (disabled && i == hovered) {
                c.text(Fonts.TEXT, Fonts.TEXT.trim(item.disabled.getString(), 9f, item.w - 16f),
                        item.x + 41f, item.y + item.h - 5f, 9f, Colors.alpha(ERROR, selected));
            }
            c.popAlpha();
            if (over && !disabled) {
                cursor = StandardCursors.POINTING_HAND;
            }
        }

        hoveredFlower = accountsOpen ? -1 : flowerAt(mouseX, mouseY);
        if (hoveredFlower >= 0 && hovered < 0) {
            cursor = StandardCursors.POINTING_HAND;
        }
        drawAccountChip(c, left, sh - 47f, dt, alpha, accountOverlay);
        drawCredits(c, dt, alpha);
        if (intro && age < 6.7f) {
            float welcomeIn = Easing.outCubic(Easing.clamp01((age - 3.35f) / 0.65f));
            float welcomeOut = Easing.inOutCubic(Easing.clamp01((age - 5.7f) / 0.7f));
            drawWelcome(c, welcomeIn * (1f - welcomeOut), age);
        }
        c.popAlpha();
    }

    private void drawAccountChip(Canvas c, float x, float y, float dt, float alpha, boolean dim) {
        String name = AccountManager.INSTANCE.currentName();
        boolean offline = !AccountManager.INSTANCE.originalActive();
        String sub = offline ? Lang.t("Offline account") : Lang.t("Launcher account");
        float contentW = Math.max(Fonts.TEXT_BOLD.width(name, 11.5f), Fonts.TEXT.width(sub, 9f));
        chipX = x;
        chipY = y;
        chipW = 44f + contentW + 36f;
        boolean over = inside(chipX, chipY, chipW, 34f) && !accountsOpen;
        float hover = chipHover.update(dt, over ? 1f : 0f);
        Shape chip = Shape.rect(chipX, chipY, chipW, 34f, 17f);
        c.fill(chip, Colors.lerp(0xA0081422, 0xD3183044, hover));
        c.stroke(chip, 1f, Colors.lerp(0x24FFFFFF, Colors.withAlpha(Theme.accent, 125), hover));
        c.shadow(Shape.rect(chipX + 6f, chipY + 5f, 24f, 24f, 7f), 8f, 0x55000000, false);
        if (!SkinFaces.draw(c, name, chipX + 6f, chipY + 5f, 24f)) {
            c.rect(chipX + 6f, chipY + 5f, 24f, 24f, 7f, SkinFaces.average(name));
        }
        c.text(Fonts.TEXT_BOLD, name, chipX + 39f, chipY + 12f, 11.5f, INK);
        c.text(Fonts.TEXT, sub, chipX + 39f, chipY + 24f, 9f,
                offline ? Colors.withAlpha(Theme.accent, 220) : INK_FAINT);
        c.icon(Icons.EDIT, chipX + chipW - 15f, chipY + 17f, 11f, Colors.lerp(INK_FAINT, INK, hover));
        if (over && !dim) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private final Anim chipHover = new Anim(0f, 14f);
    private final Anim creditsHover = new Anim(0f, 14f);

    private void drawCredits(Canvas c, float dt, float alpha) {
        String credits = Text.translatable("title.credits").getString();
        creditsW = Fonts.TEXT.width(credits, 9f);
        creditsX = sw - Math.max(24f, sw * 0.04f) - creditsW;
        boolean over = inside(creditsX, sh - 30f, creditsW, 16f);
        float hover = creditsHover.update(dt, over ? 1f : 0f);
        c.text(Fonts.TEXT, credits, creditsX, sh - 21f, 9f, Colors.lerp(INK_FAINT, INK_DIM, hover));
        c.rect(creditsX, sh - 14f, creditsW * hover, 1f, 0.5f, Colors.alpha(Theme.accent, hover));
        if (over) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private static void drawFlowerMark(Canvas c, float x, float y, float radius, float time,
                                       int petals, int center, float alpha) {
        c.pushAlpha(alpha);
        c.shadow(Shape.circle(x, y, radius * 0.75f), radius * 1.4f,
                Colors.withAlpha(petals, 80), false);
        for (int i = 0; i < 8; i++) {
            float angle = time * 0.055f + i * (float) (Math.PI * 0.25);
            float px = x + (float) Math.cos(angle) * radius * 0.35f;
            float py = y + (float) Math.sin(angle) * radius * 0.35f;
            c.icon(Icons.DROP, px, py, radius * 0.72f, angle + (float) Math.PI * 0.5f,
                    Colors.lerp(petals, 0xFFFFFFFF, 0.23f));
        }
        c.circle(x, y, radius * 0.22f, center);
        c.popAlpha();
    }

    private static float fract01(float x) {
        return x - (float) Math.floor(x);
    }

    private void drawAccounts(Canvas c, float dt, boolean live) {
        AccountManager manager = AccountManager.INSTANCE;
        List<AccountManager.Account> saved = manager.accounts();
        int rows = saved.size() + 1;
        int shown = Math.min(rows, ROWS_SHOWN);
        float headerH = 54f;
        float listH = shown * ROW_H;
        accountW = Math.min(354f, sw - 32f);
        accountH = headerH + listH + 14f + 36f + 35f;
        accountX = (sw - accountW) * 0.5f;
        accountY = Math.max(20f, (sh - accountH) * 0.5f);
        Shape panel = Shape.rect(accountX, accountY, accountW, accountH, 20f);
        c.shadow(panel, 34f, 0xA0000000, true);
        c.backdrop(panel, 0xE9081525);
        c.fill(panel, 0xCA081525);
        c.stroke(panel, 1f, 0x38FFFFFF);

        c.text(Fonts.DISPLAY, Lang.t("Accounts"), accountX + 18f, accountY + 22f, 18f, INK);
        c.text(Fonts.TEXT, Lang.t("Nickname for servers without a license"), accountX + 18f,
                accountY + 41f, 9f, INK_FAINT);
        closeX = accountX + accountW - 34f;
        closeY = accountY + 11f;
        boolean overClose = live && inside(closeX, closeY, 24f, 24f);
        Shape close = Shape.rect(closeX, closeY, 24f, 24f, 12f);
        c.fill(close, overClose ? 0x2CFFFFFF : 0x14FFFFFF);
        c.icon(Icons.CLOSE, closeX + 12f, closeY + 12f, 11f, overClose ? INK : INK_DIM);
        if (overClose) {
            cursor = StandardCursors.POINTING_HAND;
        }

        listTop = accountY + headerH;
        accountScrollRows = Math.max(0, rows - ROWS_SHOWN);
        float offset = accountScroll.get();
        c.pushClip(accountX + 10f, listTop, accountW - 20f, listH);
        for (int i = 0; i < rows; i++) {
            float rowY = listTop + i * ROW_H - offset * ROW_H;
            if (rowY + ROW_H < listTop || rowY > listTop + listH) {
                continue;
            }
            boolean launcher = i == 0;
            String name = launcher ? manager.originalName() : saved.get(i - 1).name();
            boolean active = launcher ? manager.originalActive() : manager.isActive(name);
            boolean over = live && inside(accountX + 10f, rowY, accountW - 20f, ROW_H - 2f)
                    && mouseY >= listTop && mouseY <= listTop + listH;
            float hover = accountHover[Math.min(i, accountHover.length - 1)].update(dt, over ? 1f : 0f);
            Shape row = Shape.rect(accountX + 10f, rowY + 1f, accountW - 20f, ROW_H - 3f, 10f);
            c.fill(row, Colors.lerp(active ? 0x1DFFFFFF : 0x080C15, 0x24FFFFFF, hover));
            if (active) {
                c.stroke(row, 1f, Colors.withAlpha(Theme.accent, 110));
            }
            float faceX = accountX + 18f;
            float faceY = rowY + 6f;
            if (!SkinFaces.draw(c, name, faceX, faceY, 24f)) {
                c.rect(faceX, faceY, 24f, 24f, 7f, SkinFaces.average(name));
            }
            c.text(Fonts.TEXT_BOLD, name, accountX + 52f, rowY + 13f, 11.5f, INK);
            String sub = launcher ? Lang.t("Launcher account") : lastUsed(saved.get(i - 1).lastUsed());
            c.text(Fonts.TEXT, sub, accountX + 52f, rowY + 26f, 9f, INK_FAINT);
            if (!launcher && hover > 0.05f) {
                float deleteX = accountX + accountW - 29f;
                c.icon(Icons.DELETE, deleteX, rowY + ROW_H * 0.5f, 12f,
                        over && mouseX >= deleteX - 11f ? ERROR : Colors.alpha(INK_DIM, hover));
            } else if (active) {
                c.icon(Icons.CHECK_CIRCLE, accountX + accountW - 28f, rowY + ROW_H * 0.5f, 13f, Theme.accent);
            }
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
        }
        c.popClip();
        if (accountScrollRows > 0) {
            float trackH = listH - 8f;
            float knobH = Math.max(16f, trackH * ROWS_SHOWN / rows);
            float knobY = listTop + 4f + (trackH - knobH) * (offset / accountScrollRows);
            c.rect(accountX + accountW - 8f, listTop + 4f, 2f, trackH, 1f, 0x24FFFFFF);
            c.rect(accountX + accountW - 8.5f, knobY, 3f, knobH, 1.5f, 0x70FFFFFF);
        }

        fieldY = listTop + listH + 13f;
        float startX = accountX + 12f;
        float fieldW = accountW - 124f;
        float diceX = accountX + accountW - 104f;
        float addX = accountX + accountW - 68f;
        float wiggle = (float) Math.sin(shake * 36f) * shake * 5f;
        Shape input = Shape.rect(startX + wiggle, fieldY, fieldW, 34f, 11f);
        c.fill(input, fieldFocused ? 0x2AFFFFFF : 0x18FFFFFF);
        c.stroke(input, 1f, accountError != null ? Colors.withAlpha(ERROR, 180)
                : fieldFocused ? Colors.withAlpha(Theme.accent, 180) : 0x22FFFFFF);
        if (nickname.length() == 0) {
            c.text(Fonts.TEXT, Lang.t("New nickname"), startX + 11f + wiggle, fieldY + 17f, 10.5f, INK_FAINT);
        }
        c.text(Fonts.TEXT_BOLD, nickname.toString(), startX + 11f + wiggle, fieldY + 17f, 10.5f, INK);
        if (fieldFocused && caret % 1f < 0.55f) {
            float caretX = startX + 12f + wiggle + Fonts.TEXT_BOLD.width(nickname.toString(), 10.5f);
            c.rect(caretX, fieldY + 10f, 1.4f, 14f, 0.7f, Theme.accent);
        }
        boolean overDice = live && inside(diceX, fieldY + 3f, 30f, 28f);
        Shape dice = Shape.rect(diceX, fieldY + 3f, 30f, 28f, 10f);
        c.fill(dice, overDice ? 0x28FFFFFF : 0x14FFFFFF);
        c.icon(Icons.REFRESH, diceX + 15f, fieldY + 17f, 12f, overDice ? INK : INK_DIM);
        boolean overAdd = live && inside(addX, fieldY, accountW - (addX - accountX) - 12f, 34f);
        Shape add = Shape.rect(addX, fieldY, accountW - (addX - accountX) - 12f, 34f, 11f);
        c.fill(add, Colors.lerp(Colors.withAlpha(Theme.accent, 190), Theme.accent, overAdd ? 0.22f : 0f));
        c.textCentered(Fonts.TEXT_BOLD, Lang.t("Add"), addX + add.width() * 0.5f, fieldY + 17f, 10.5f, 0xFF08111A);
        if (overDice || overAdd) {
            cursor = StandardCursors.POINTING_HAND;
        } else if (live && inside(startX, fieldY, fieldW, 34f)) {
            cursor = StandardCursors.IBEAM;
        }
        String note = accountError != null ? accountError : Lang.t("Takes effect on the next world or server");
        c.text(Fonts.TEXT, note, accountX + 14f, fieldY + 49f, 9f,
                accountError == null ? INK_FAINT : ERROR);
    }

    private static String lastUsed(long when) {
        if (when <= 0L) {
            return Lang.t("Never used");
        }
        long minutes = Math.max(0L, (System.currentTimeMillis() - when) / 60_000L);
        if (minutes < 1L) {
            return Lang.t("Just now");
        }
        if (minutes < 60L) {
            return Lang.f("%s min ago", minutes);
        }
        long hours = minutes / 60L;
        return hours < 24L ? Lang.f("%s h ago", hours) : Lang.f("%s d ago", hours / 24L);
    }

    private boolean inside(float x, float y, float w, float h) {
        return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
    }

    // ------------------------------------------------------------------ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        Sounds.userInput();
        float x = AquaRenderer.fromGuiScaled(click.x());
        float y = AquaRenderer.fromGuiScaled(click.y());
        mouseX = x;
        mouseY = y;
        int button = click.button();

        if (intro && age < INTRO_END) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (accountsClick(x, y, button)) {
                return true;
            }
        } else if (button == 0 && hovered >= 0 && hovered < items.size()) {
            activate(items.get(hovered));
            return true;
        }
        if (button == 0) {
            if (!accountsOpen && inside(chipX, chipY, chipW, 34f)) {
                openAccounts(true);
                return true;
            }
            if (inside(creditsX, sh - 30f, creditsW, 16f)) {
                Sounds.menu(Sfx.CLICK);
                client.setScreen(new CreditsAndAttributionScreen(this));
                return true;
            }
            int flower = flowerAt(x, y);
            if (flower >= 0) {
                pulseFlower = flower;
                pulseAge = 0f;
                Sounds.flowerNote(noteSequence++ + flower);
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    private boolean accountsClick(float x, float y, int button) {
        AccountManager manager = AccountManager.INSTANCE;
        float w = accountW;
        if (inside(closeX, closeY, 24f, 24f)) {
            openAccounts(false);
            return true;
        }
        List<AccountManager.Account> saved = manager.accounts();
        int rows = saved.size() + 1;
        float listH = Math.min(rows, ROWS_SHOWN) * ROW_H;
        if (y >= listTop && y <= listTop + listH && x >= accountX + 10f && x <= accountX + w - 10f) {
            int row = (int) Math.floor((y - listTop) / ROW_H + accountScroll.get());
            if (row >= 0 && row < rows) {
                if (row == 0) {
                    manager.restoreOriginal();
                    Sounds.menu(Sfx.CLICK);
                } else {
                    String name = saved.get(row - 1).name();
                    if (button == 1 || x >= accountX + w - 45f) {
                        manager.remove(name);
                        Sounds.menu(Sfx.SWITCH_OFF);
                        accountScroll.target(Math.min(accountScroll.target(), Math.max(0, rows - 1 - ROWS_SHOWN)));
                    } else {
                        manager.login(name);
                        Sounds.menu(Sfx.CLICK);
                    }
                }
                fieldFocused = false;
                return true;
            }
        }
        float fieldW = accountW - 124f;
        float startX = accountX + 12f;
        float diceX = accountX + accountW - 104f;
        float addX = accountX + accountW - 68f;
        if (inside(diceX, fieldY + 3f, 30f, 28f)) {
            nickname.setLength(0);
            nickname.append(manager.randomName());
            accountError = null;
            fieldFocused = true;
            caret = 0f;
            Sounds.menu(Sfx.TICK);
            return true;
        }
        if (inside(startX, fieldY, fieldW, 34f)) {
            fieldFocused = true;
            caret = 0f;
            return true;
        }
        if (inside(addX, fieldY, accountW - (addX - accountX) - 12f, 34f)) {
            submitAccount();
            return true;
        }
        if (!inside(accountX, accountY, accountW, accountH)) {
            openAccounts(false);
            return true;
        }
        fieldFocused = false;
        return true;
    }

    private void submitAccount() {
        String name = nickname.toString().trim();
        if (!AccountManager.validName(name)) {
            accountError = Lang.t("3 to 16 characters: latin letters, digits and _");
            shake = 1f;
            Sounds.menu(Sfx.SWITCH_OFF);
            return;
        }
        if (!AccountManager.INSTANCE.add(name)) {
            accountError = Lang.t("Account already exists");
            shake = 0.8f;
            Sounds.menu(Sfx.SWITCH_OFF);
            return;
        }
        AccountManager.INSTANCE.login(name);
        nickname.setLength(0);
        accountError = null;
        Sounds.menu(Sfx.SWITCH_ON);
    }

    private void openAccounts(boolean open) {
        if (accountsOpen == open) {
            return;
        }
        accountsOpen = open;
        fieldFocused = false;
        accountError = null;
        caret = 0f;
        Sounds.menu(open ? Sfx.OPEN : Sfx.CLOSE);
    }

    private void skipIntro() {
        age = INTRO_END;
        pulseAge = 10f;
    }

    private void activate(Item item) {
        if (item.disabled != null) {
            return;
        }
        Sounds.menu(Sfx.CLICK);
        item.action.run();
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (accountsOpen && accountScrollRows > 0) {
            float target = accountScroll.target() - (float) Math.signum(verticalAmount);
            accountScroll.target(Math.max(0f, Math.min(accountScrollRows, target)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        Sounds.userInput();
        int key = input.key();
        if (intro && age < INTRO_END) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                if (fieldFocused && nickname.length() > 0) {
                    nickname.setLength(0);
                    accountError = null;
                } else {
                    openAccounts(false);
                }
                return true;
            }
            if (fieldFocused) {
                if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                    submitAccount();
                } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
                    if (nickname.length() > 0) {
                        if (input.hasCtrl()) {
                            nickname.setLength(0);
                        } else {
                            nickname.setLength(nickname.length() - 1);
                        }
                    }
                    accountError = null;
                    caret = 0f;
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_V) {
                    String clipboard = client.keyboard.getClipboard();
                    if (clipboard != null) {
                        for (char ch : clipboard.toCharArray()) {
                            type(ch);
                        }
                    }
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_A) {
                    nickname.setLength(0);
                }
                return true;
            }
        }
        ClickGuiModule gui = ModuleManager.get(ClickGuiModule.class);
        if (gui != null && key == gui.bind().key() && key > 0) {
            Sounds.menu(Sfx.OPEN);
            gui.open();
            return true;
        }
        if (!accountsOpen && !items.isEmpty()) {
            if (key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_TAB && !input.hasShift()) {
                focused = focused < 0 ? 0 : (focused + 1) % items.size();
                Sounds.menu(Sfx.TICK);
                return true;
            }
            if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_TAB && input.hasShift()) {
                focused = focused <= 0 ? items.size() - 1 : focused - 1;
                Sounds.menu(Sfx.TICK);
                return true;
            }
            if ((key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE)
                    && focused >= 0) {
                activate(items.get(focused));
                return true;
            }
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!accountsOpen || !fieldFocused || !input.isValidChar()) {
            return super.charTyped(input);
        }
        for (char ch : input.asString().toCharArray()) {
            type(ch);
        }
        return true;
    }

    private void type(char ch) {
        if (nickname.length() >= 16) {
            shake = 0.5f;
            return;
        }
        if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9' || ch == '_') {
            nickname.append(ch);
            accountError = null;
            caret = 0f;
        } else if (ch == ' ') {
            nickname.append('_');
            caret = 0f;
        } else {
            shake = 0.5f;
            accountError = Lang.t("3 to 16 characters: latin letters, digits and _");
        }
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        this.mouseX = AquaRenderer.fromGuiScaled(mouseX);
        this.mouseY = AquaRenderer.fromGuiScaled(mouseY);
        super.mouseMoved(mouseX, mouseY);
    }
}
