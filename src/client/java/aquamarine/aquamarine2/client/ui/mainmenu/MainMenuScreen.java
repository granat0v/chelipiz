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
import aquamarine.aquamarine2.client.ui.anim.Spring;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.AccessibilityOptionsScreen;
import net.minecraft.client.gui.screen.option.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * The Aquamarine title screen. A hand rises out of the dark holding a phone, switches it on, steps aside, and the menu
 * comes in on the left: everything the vanilla title screen offers (singleplayer, multiplayer, options,
 * language, accessibility, credits, quit), the mods list when Mod Menu is installed, the ClickGui and our account
 * manager. Buttons other mods add to the screen are still drawn and work.
 */
public final class MainMenuScreen extends Screen implements UiLayer {
    static final int INK = 0xFFF2F4F8;
    static final int INK_DIM = 0xB0DCE1EA;
    static final int INK_FAINT = 0x5EDCE1EA;
    static final int ERROR = 0xFFF2777A;

    // timeline of the full intro, seconds
    private static final float RISE_A = 0.15f;
    private static final float RISE_B = 2.05f;
    private static final float PRESS_A = 2.3f;
    private static final float PRESS_B = 2.75f;
    private static final float SWITCH = 2.52f;
    private static final float SHIFT_A = 3.45f;
    private static final float SHIFT_B = 4.65f;
    private static final float UI_FULL = 4.05f;
    // the short entrance (back from a world)
    private static final float SHORT_RISE = 1.15f;
    private static final float UI_SHORT = 0.3f;

    private static final float ITEM_H = 30f;
    private static final float LABEL = 13.5f;
    private static final float PANEL_W = 290f;
    private static final float ROW_H = 40f;
    private static final int ROWS_SHOWN = 5;

    private static boolean introPlayed;

    private final MenuRig rig = new MenuRig();
    private final PhoneUi phone = new PhoneUi();
    private final boolean full;
    private float t;
    private boolean fast;
    private boolean switched;
    private long lastNanos;
    private float lookX;
    private float lookY;
    private float shift;
    /** Seconds since we came back from another menu (the hand rises again, quicker). */
    private float back = 100f;

    // the keys of the phone: pressed amounts (left, middle, right)
    private float keyL;
    private float keyM;
    private float keyR;
    private boolean overPhone;

    private float sw = 960f;
    private float sh = 540f;
    private float mouseX = -1000f;
    private float mouseY = -1000f;
    private Cursor cursor = StandardCursors.ARROW;

    // ------------------------------------------------------------------ menu items

    private final class Item {
        final String label;
        final int icon;
        final Runnable action;
        final Text disabled;
        final Anim hover = new Anim(0f, 14f);
        float y;
        float w;

        Item(String label, int icon, Runnable action, Text disabled) {
            this.label = label;
            this.icon = icon;
            this.action = action;
            this.disabled = disabled;
        }
    }

    private final List<Item> items = new ArrayList<>();
    private final Spring pillY = new Spring(0f, 260f, 27f);
    private final Spring pillW = new Spring(120f, 260f, 27f);
    private final Anim pillA = new Anim(0f, 10f);
    private int hovered = -1;
    private int focused = -1;
    private float columnX;

    // top right and bottom
    private final Anim guiHover = new Anim(0f, 14f);
    private final Anim langHover = new Anim(0f, 14f);
    private final Anim accessHover = new Anim(0f, 14f);
    private final Anim chipHover = new Anim(0f, 14f);
    private final Anim creditsHover = new Anim(0f, 14f);
    private float guiX;
    private float guiW;
    private float langX;
    private float accessX;
    private float topY;
    private float chipX;
    private float chipY;
    private float chipW;
    private float creditsX;
    private float creditsW;

    // ------------------------------------------------------------------ accounts panel

    private boolean accountsOpen;
    private final Anim accounts = new Anim(0f, 7f);
    private final StringBuilder field = new StringBuilder();
    private boolean fieldFocused;
    private float caret;
    private float shake;
    private String error;
    private final Anim[] rowHover = new Anim[64];
    private final Anim scroll = new Anim(0f, 14f);
    private int scrollRows;
    private float panelX;
    private float panelTop;
    private float listTop;
    private float fieldY;
    private float closeX;
    private float closeY;
    private final Anim closeHover = new Anim(0f, 14f);
    private final Anim addHover = new Anim(0f, 14f);
    private final Anim diceHover = new Anim(0f, 14f);

    public MainMenuScreen() {
        this(!introPlayed || fullIntroSetting());
    }

    public MainMenuScreen(boolean fullIntro) {
        super(Text.translatable("narrator.screen.title"));
        this.full = fullIntro && handOn();
        introPlayed = true;
        for (int i = 0; i < rowHover.length; i++) {
            rowHover[i] = new Anim(0f, 14f);
        }
        phone.host(new PhoneUi.Host() {
            @Override
            public List<PhoneUi.Entry> menu() {
                List<PhoneUi.Entry> out = new ArrayList<>();
                for (Item item : items) {
                    if (item.disabled == null) {
                        out.add(new PhoneUi.Entry(item.label, item.icon, false, () -> activate(item)));
                    }
                }
                out.add(out.size() - 1, new PhoneUi.Entry("Aquamarine", Icons.LOGO, false, () -> {
                    Sounds.menu(Sfx.OPEN);
                    client.setScreen(new aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen(MainMenuScreen.this));
                }));
                return out;
            }

            @Override
            public List<PhoneUi.Entry> contacts() {
                AccountManager am = AccountManager.INSTANCE;
                List<PhoneUi.Entry> out = new ArrayList<>();
                out.add(new PhoneUi.Entry(am.originalName(), Icons.USER, am.originalActive(), () -> {
                    am.restoreOriginal();
                    Sounds.menu(Sfx.CLICK);
                }));
                for (AccountManager.Account a : am.accounts()) {
                    out.add(new PhoneUi.Entry(a.name(), Icons.USER, am.isActive(a.name()), () -> {
                        am.login(a.name());
                        Sounds.menu(Sfx.CLICK);
                    }));
                }
                out.add(new PhoneUi.Entry(Lang.t("Manage accounts"), Icons.EDIT, false, () -> openAccounts(true)));
                return out;
            }
        });
        if (!this.full) {
            phone.switchOn();
            phone.skipBoot();
            switched = true;
        }
    }

    private static boolean fullIntroSetting() {
        MainMenu m = MainMenu.get();
        return m != null && m.fullIntro.isEnabled();
    }

    private static boolean handOn() {
        MainMenu m = MainMenu.get();
        return m == null || m.hand.isEnabled();
    }

    private float uiStart() {
        if (!handOn()) {
            return 0.25f;
        }
        return full ? UI_FULL : UI_SHORT;
    }

    // ------------------------------------------------------------------ vanilla screen plumbing

    @Override
    protected void init() {
        // coming back from a vanilla menu (not from the ClickGui, which keeps the scene running underneath)
        if (lastNanos != 0L && System.nanoTime() - lastNanos > 250_000_000L && t > uiStart()) {
            back = 0f;
        }
        items.clear();
        Text blocked = multiplayerDisabledText();
        items.add(new Item(Text.translatable("menu.singleplayer").getString(), Icons.CUBE,
                () -> client.setScreen(new SelectWorldScreen(this)), null));
        items.add(new Item(Text.translatable("menu.multiplayer").getString(), Icons.SERVER, () -> {
            Screen next = client.options.skipMultiplayerWarning ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this);
            client.setScreen(next);
        }, blocked));
        Screen mods = modsScreenProbe();
        if (mods != null) {
            items.add(new Item(Lang.t("Mods"), Icons.LAYERS, () -> {
                Screen s = modsScreen();
                if (s != null) {
                    client.setScreen(s);
                }
            }, null));
        }
        items.add(new Item(Text.translatable("menu.options").getString(), Icons.SETTINGS,
                () -> client.setScreen(new OptionsScreen(this, client.options)), null));
        items.add(new Item(Text.translatable("menu.quit").getString(), Icons.POWER, () -> client.scheduleStop(), null));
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

    /** True when Mod Menu is there (its screen class is looked up only then). */
    private Screen modsScreenProbe() {
        return FabricLoader.getInstance().isModLoaded("modmenu") ? this : null;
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
        // widgets other mods put on the title screen
        super.render(context, mouseX, mouseY, deltaTicks);
        context.setCursor(cursor);
    }

    // ------------------------------------------------------------------ the scene

    /** Advances the clock; called from both passes of a frame, the second call gets a tiny step. */
    private float advance() {
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0f : Math.min(0.1f, (now - lastNanos) / 1.0e9f);
        lastNanos = now;
        if (MenuBackdrop.splashCovers()) {
            return 0f;
        }
        if (fast && t < uiStart()) {
            dt *= 3.5f;
        }
        t += dt;
        back += dt;
        return dt;
    }

    /** Drawn under the vanilla GUI by {@link MenuBackdrop}; {@code interactive} is false under the ClickGui. */
    void renderScene(boolean interactive) {
        float dt = advance();
        MinecraftClient mc = MinecraftClient.getInstance();
        Window window = mc.getWindow();
        float scale = AquaRenderer.scaleNow();
        sw = window.getFramebufferWidth() / scale;
        sh = window.getFramebufferHeight() / scale;
        float mx = (float) (mc.mouse.getX() * window.getFramebufferWidth() / Math.max(1, window.getWidth())) / scale;
        float my = (float) (mc.mouse.getY() * window.getFramebufferHeight() / Math.max(1, window.getHeight())) / scale;

        float tx = interactive ? Easing.clamp01(mx / sw) * 2f - 1f : 0f;
        float ty = interactive ? Easing.clamp01(my / sh) * 2f - 1f : 0f;
        float k = 1f - (float) Math.exp(-dt * 2.6f);
        lookX += (tx - lookX) * k;
        lookY += (ty - lookY) * k;

        boolean hand = handOn();
        if (hand) {
            keyL = Math.max(0f, keyL - dt * 5f);
            keyM = Math.max(0f, keyM - dt * 5f);
            keyR = Math.max(0f, keyR - dt * 5f);
            pose();
            float[] p = phonePoint(mx, my);
            float[] d = displayPoint(p);
            overPhone = interactive && onPhone(p);
            phone.pointer(interactive && d != null ? d[0] : -1f, d != null ? d[1] : -1f);
            phone.update(dt, interactive ? Math.max(-1f, Math.min(1f, (mx / sw - 0.5f) * 2f)) : 0f,
                    interactive ? Math.max(-1f, Math.min(1f, (my / sh - 0.5f) * 2f)) : 0f);
        }

        MenuScene.Frame f = new MenuScene.Frame();
        float aspect = sw / Math.max(1f, sh);
        f.scene = hand;
        f.rig = hand ? rig : null;
        f.phone = phone;
        f.power = hand ? Math.min(1.15f, phone.backlight()) : 0f;
        f.keyL = keyL;
        f.keyM = keyM;
        f.keyR = keyR;
        f.glow = 0.16f + 0.26f * Math.min(1f, f.power);
        f.lightX = (hand ? rig.x / (5f * aspect) : 0.4f) * 0.45f;
        f.lightY = -0.12f;
        f.driftX = lookX * 0.03f;
        f.driftY = -lookY * 0.02f;
        if (!hand) {
            float side = sideX(aspect);
            f.logo = true;
            f.logoX = side / 5f;
            f.logoY = 0.02f;
            f.logoSize = 0.2f;
            f.logoGrow = Easing.outCubic(Easing.clamp01((t - 0.05f) / 1.1f));
            f.logoAlpha = Easing.clamp01(t / 0.35f);
            f.barAlpha = 0f;
        }
        MenuScene.render(f);
    }

    /** Stage x of the phone once it stepped aside. */
    private float sideX(float aspect) {
        float half = 5f * aspect;
        return Math.max(1.6f, Math.min(half * 0.42f, half - 2.4f));
    }

    private static float seg(float t, float a, float b) {
        return Easing.clamp01((t - a) / (b - a));
    }

    private static float smooth(float x) {
        return x * x * (3f - 2f * x);
    }

    private void pose() {
        float aspect = sw / Math.max(1f, sh);
        float side = sideX(aspect);
        float restY = -0.25f;
        float settle;
        rig.scale = 2.55f;
        if (full) {
            float rise = Easing.outCubic(seg(t, RISE_A, RISE_B));
            shift = Easing.inOutCubic(seg(t, SHIFT_A, SHIFT_B));
            rig.x = Easing.lerp(0.4f, side, shift);
            rig.y = Easing.lerp(-13f, restY, rise);
            rig.roll = Easing.lerp(-0.22f, 0.03f, rise) - 0.02f * shift;
            // the thumb pushes the middle key: the whole hand gives a little
            float press = (float) Math.sin(Math.PI * seg(t, PRESS_A, PRESS_B));
            keyM = Math.max(keyM, press);
            rig.y -= 0.05f * press;
            if (!switched && t >= SWITCH) {
                switched = true;
                phone.switchOn();
                Sounds.menu(Sfx.SWITCH_ON);
            }
            settle = SHIFT_B;
        } else {
            float rise = Easing.outCubic(seg(t, 0f, SHORT_RISE));
            shift = 1f;
            rig.x = side;
            rig.y = Easing.lerp(-13f, restY, rise);
            rig.roll = Easing.lerp(-0.16f, 0.01f, rise);
            settle = SHORT_RISE * 0.6f;
        }
        float again = 1f - Easing.outCubic(Easing.clamp01(back / 0.8f));
        rig.y -= 10f * again;
        rig.roll -= 0.08f * again;
        float idle = smooth(seg(t, settle - 0.6f, settle + 1.2f));
        rig.y += idle * 0.06f * (float) Math.sin(t * 1.05f);
        rig.roll += idle * 0.01f * (float) Math.sin(t * 0.77f + 1.3f);
        rig.roll -= idle * lookX * 0.015f;
        rig.x += idle * lookX * 0.08f;
        rig.y -= idle * lookY * 0.05f;
        float vib = phone.vibration();
        if (vib > 0f) {
            rig.x += 0.016f * vib * (float) Math.sin(t * 97f);
            rig.roll += 0.006f * vib * (float) Math.sin(t * 83f);
        }
        rig.update();
    }

    /** Logical screen point -> phone space. */
    private float[] phonePoint(float mx, float my) {
        float aspect = sw / Math.max(1f, sh);
        float nx = (mx / Math.max(1f, sw) * 2f - 1f) * aspect;
        float ny = 1f - my / Math.max(1f, sh) * 2f;
        return rig.toPhone(nx, ny);
    }

    private static boolean onPhone(float[] p) {
        return Math.abs(p[0]) <= MenuRig.PW && Math.abs(p[1]) <= 1f;
    }

    /** Phone point -> display (logical units of {@link PhoneUi}), or null off the display. */
    private static float[] displayPoint(float[] p) {
        float u = (p[0] - MenuRig.SCR_CX) / MenuRig.SCR_HX * 0.5f + 0.5f;
        float v = 0.5f - (p[1] - MenuRig.SCR_CY) / MenuRig.SCR_HY * 0.5f;
        if (u < 0f || u > 1f || v < 0f || v > 1f) {
            return null;
        }
        return new float[]{u * PhoneUi.W, v * PhoneUi.H};
    }

    /** Which key of the phone is at a phone point: 0 left, 1 middle, 2 right, -1 none. */
    private static int keyAt(float[] p) {
        float dy = p[1] - MenuRig.KEY_Y;
        if (Math.hypot(p[0], dy) <= MenuRig.KEY_MID_R * 1.15f) {
            return 1;
        }
        if (Math.hypot(p[0] + MenuRig.KEY_SIDE_X, dy) <= MenuRig.KEY_SIDE_R * 1.3f) {
            return 0;
        }
        if (Math.hypot(p[0] - MenuRig.KEY_SIDE_X, dy) <= MenuRig.KEY_SIDE_R * 1.3f) {
            return 2;
        }
        return -1;
    }

    /** A click on the phone; true when it hit it. */
    private boolean phoneClick(float mx, float my) {
        float[] p = phonePoint(mx, my);
        if (!onPhone(p)) {
            return false;
        }
        int key = keyAt(p);
        boolean did;
        if (key == 0) {
            keyL = 1f;
            did = phone.left();
        } else if (key == 1) {
            keyM = 1f;
            did = phone.ok();
        } else if (key == 2) {
            keyR = 1f;
            did = phone.right();
        } else {
            float[] d = displayPoint(p);
            did = d != null && phone.click(d[0], d[1]);
            if (d == null) {
                phone.poke();
            }
        }
        if (did || key >= 0) {
            Sounds.menu(Sfx.TICK);
        }
        return true;
    }

    // ------------------------------------------------------------------ the interface

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        advance();
        sw = c.width() / AquaRenderer.uiScale();
        sh = c.height() / AquaRenderer.uiScale();
        mouseX = mx;
        mouseY = my;
        cursor = StandardCursors.ARROW;
        if (MenuBackdrop.splashCovers()) {
            return;
        }
        float ui = Math.min(t - uiStart(), back + 0.15f);
        if (ui <= 0f) {
            return;
        }
        accounts.update(dt, accountsOpen ? 1f : 0f);
        float a = Easing.inOutCubic(accounts.get());
        caret += dt;
        shake = Math.max(0f, shake - dt * 2.4f);

        float left = Math.max(34f, sw * 0.085f);
        columnX = left;
        if (a < 0.999f) {
            c.pushAlpha(1f - a);
            c.pushTranslate(-24f * a, 0f);
            column(c, left, ui, dt, a < 0.5f);
            c.popTransform();
            c.popAlpha();
        }
        if (a > 0.001f) {
            c.pushAlpha(a);
            c.pushTranslate(24f * (1f - a), 0f);
            accountsPanel(c, left, dt, a > 0.5f);
            c.popTransform();
            c.popAlpha();
        }
        corners(c, ui, dt);
    }

    private float appear(float ui, int index) {
        return Easing.outCubic(Easing.clamp01((ui - 0.06f * index) / 0.55f));
    }

    private void column(Canvas c, float x, float ui, float dt, boolean live) {
        float total = items.size() * ITEM_H;
        float top = Math.max(24f, (sh - total) * 0.5f);

        // items, with one pill gliding to the one under the cursor
        float y0 = top;
        int over = -1;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            item.y = y0 + i * ITEM_H + ITEM_H * 0.5f;
            item.w = 26f + Fonts.TEXT_BOLD.width(item.label, LABEL) + 30f;
            if (live && mouseX >= x - 12f && mouseX <= x + Math.max(item.w, 200f) && Math.abs(mouseY - item.y) <= ITEM_H * 0.5f
                    && appear(ui, i) > 0.6f) {
                over = i;
            }
        }
        hovered = over;
        int lit = over >= 0 ? over : focused;
        if (lit >= 0) {
            Item item = items.get(lit);
            if (pillA.get() < 0.02f) {
                pillY.snap(item.y);
                pillW.snap(item.w);
            }
            pillY.target(item.y);
            pillW.target(item.w);
        }
        pillY.update(dt);
        pillW.update(dt);
        pillA.update(dt, lit >= 0 ? 1f : 0f);
        if (pillA.get() > 0.01f) {
            boolean off = lit >= 0 && items.get(lit).disabled != null;
            float pa = pillA.get();
            Shape pill = Shape.rect(x - 12f, pillY.get() - 13f, pillW.get(), 26f, 13f);
            c.fill(pill, Colors.alpha(off ? 0x0CFFFFFF : 0x14FFFFFF, pa));
            c.stroke(pill, 1f, Colors.alpha(0x14FFFFFF, pa));
            if (!off) {
                c.rect(x - 7f, pillY.get() - 5f, 2.5f, 10f, 1.25f, Colors.alpha(Theme.accent, pa));
            }
        }
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            float in = appear(ui, i);
            if (in <= 0f) {
                continue;
            }
            float hv = item.hover.update(dt, i == lit ? 1f : 0f);
            boolean off = item.disabled != null;
            int color = off ? INK_FAINT : Colors.lerp(INK_DIM, INK, hv);
            float ox = (1f - in) * -16f + hv * 3f;
            c.pushAlpha(in);
            c.icon(item.icon, x + 7f + ox, item.y, 14f, off ? INK_FAINT : Colors.lerp(INK_FAINT, Theme.accent, hv));
            c.text(Fonts.TEXT_BOLD, item.label, x + 26f + ox, item.y + 0.5f, LABEL, color);
            c.popAlpha();
            if (off && i == over) {
                cursor = StandardCursors.ARROW;
                String reason = item.disabled.getString();
                c.text(Fonts.TEXT, Fonts.TEXT.trim(reason, 9.5f, Math.max(160f, sw * 0.5f - x)),
                        x + item.w, item.y + 0.5f, 9.5f, Colors.alpha(ERROR, hv));
            } else if (i == over) {
                cursor = StandardCursors.POINTING_HAND;
            }
        }
    }

    /** The account chip, the top right buttons and the copyright line. */
    private void corners(Canvas c, float ui, float dt) {
        float in = Easing.outCubic(Easing.clamp01((ui - 0.35f) / 0.6f));
        if (in <= 0f) {
            return;
        }
        c.pushAlpha(in);
        boolean live = in > 0.6f;

        // top right: ClickGui, language, accessibility
        topY = 26f;
        float right = sw - Math.max(26f, sw * 0.035f);
        String guiLabel = "ClickGui";
        guiW = 30f + Fonts.TEXT_BOLD.width(guiLabel, 11f) + 12f;
        guiX = right - guiW;
        accessX = guiX - 10f - 26f;
        langX = accessX - 6f - 26f;
        boolean overGui = live && inside(guiX, topY - 13f, guiW, 26f);
        boolean overAccess = live && inside(accessX, topY - 13f, 26f, 26f);
        boolean overLang = live && inside(langX, topY - 13f, 26f, 26f);
        float hg = guiHover.update(dt, overGui ? 1f : 0f);
        float ha = accessHover.update(dt, overAccess ? 1f : 0f);
        float hl = langHover.update(dt, overLang ? 1f : 0f);
        Shape gui = Shape.rect(guiX, topY - 13f, guiW, 26f, 13f);
        c.fill(gui, Colors.lerp(0x10FFFFFF, 0x1EFFFFFF, hg));
        c.stroke(gui, 1f, Colors.lerp(0x16FFFFFF, Colors.withAlpha(Theme.accent, 110), hg));
        c.icon(Icons.LOGO, guiX + 16f, topY, 13f, Colors.lerp(INK_DIM, Theme.accent, hg));
        c.text(Fonts.TEXT_BOLD, guiLabel, guiX + 30f, topY + 0.5f, 11f, Colors.lerp(INK_DIM, INK, hg));
        roundButton(c, langX, Icons.GLOBE, hl);
        roundButton(c, accessX, Icons.EYE, ha);

        // bottom left: who we play as
        String name = AccountManager.INSTANCE.currentName();
        boolean offline = !AccountManager.INSTANCE.originalActive();
        String sub = offline ? Lang.t("Offline account") : Lang.t("Launcher account");
        chipX = columnX - 12f;
        chipY = sh - 26f - 34f;
        chipW = 12f + 24f + 10f + Math.max(Fonts.TEXT_BOLD.width(name, 11.5f), Fonts.TEXT.width(sub, 9f)) + 30f;
        boolean overChip = live && !accountsOpen && inside(chipX, chipY, chipW, 34f);
        float hc = chipHover.update(dt, overChip ? 1f : 0f);
        float ca = 1f - Easing.inOutCubic(accounts.get());
        if (ca > 0.01f) {
            c.pushAlpha(ca);
            Shape chip = Shape.rect(chipX, chipY, chipW, 34f, 17f);
            c.fill(chip, Colors.lerp(0x0EFFFFFF, 0x1AFFFFFF, hc));
            c.stroke(chip, 1f, Colors.lerp(0x12FFFFFF, 0x26FFFFFF, hc));
            face(c, name, chipX + 6f, chipY + 5f, 24f);
            c.text(Fonts.TEXT_BOLD, name, chipX + 40f, chipY + 12f, 11.5f, INK);
            c.text(Fonts.TEXT, sub, chipX + 40f, chipY + 24f, 9f, offline ? Colors.withAlpha(Theme.accent, 220) : INK_FAINT);
            c.icon(Icons.EDIT, chipX + chipW - 16f, chipY + 17f, 11f, Colors.lerp(INK_FAINT, INK, hc));
            c.popAlpha();
        }

        // bottom right: credits, as vanilla
        String credits = Text.translatable("title.credits").getString();
        creditsW = Fonts.TEXT.width(credits, 9f);
        creditsX = right - creditsW;
        boolean overCredits = live && inside(creditsX, sh - 30f, creditsW, 16f);
        float hr = creditsHover.update(dt, overCredits ? 1f : 0f);
        c.text(Fonts.TEXT, credits, creditsX, sh - 22f, 9f, Colors.lerp(INK_FAINT, INK_DIM, hr));
        c.rect(creditsX, sh - 15f, creditsW * hr, 1f, 0.5f, Colors.alpha(INK_DIM, hr));

        if (overGui || overAccess || overLang || overChip || overCredits) {
            cursor = StandardCursors.POINTING_HAND;
        }
        c.popAlpha();
    }

    private void roundButton(Canvas c, float x, int icon, float hover) {
        Shape s = Shape.rect(x, topY - 13f, 26f, 26f, 13f);
        c.fill(s, Colors.lerp(0x0CFFFFFF, 0x1EFFFFFF, hover));
        c.stroke(s, 1f, Colors.lerp(0x12FFFFFF, 0x2AFFFFFF, hover));
        c.icon(icon, x + 13f, topY, 13f, Colors.lerp(INK_DIM, INK, hover));
    }

    private static void face(Canvas c, String name, float x, float y, float size) {
        c.shadow(Shape.rect(x, y, size, size, 5f), 8f, 0x66000000, false);
        if (!SkinFaces.draw(c, name, x, y, size)) {
            c.rect(x, y, size, size, 5f, SkinFaces.average(name));
        }
        c.stroke(Shape.rect(x - 0.5f, y - 0.5f, size + 1f, size + 1f, 2f), 1f, 0x1FFFFFFF);
    }

    private boolean inside(float x, float y, float w, float h) {
        return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
    }

    // ------------------------------------------------------------------ accounts panel

    private void accountsPanel(Canvas c, float x, float dt, boolean live) {
        AccountManager am = AccountManager.INSTANCE;
        List<AccountManager.Account> list = am.accounts();
        int rows = list.size() + 1;
        int shown = Math.min(rows, ROWS_SHOWN);
        float headH = 52f;
        float listH = shown * ROW_H;
        float total = headH + listH + 14f + 34f + 40f;
        panelX = x - 12f;
        panelTop = Math.max(24f, (sh - total) * 0.5f - 12f);
        float w = PANEL_W;

        // header
        c.text(Fonts.DISPLAY, Lang.t("Accounts"), x, panelTop + 12f, 19f, INK);
        c.text(Fonts.TEXT, Lang.t("Nickname for servers without a license"), x, panelTop + 33f, 10f, INK_FAINT);
        closeX = x + w - 26f;
        closeY = panelTop;
        float hClose = closeHover.update(dt, live && inside(closeX, closeY, 26f, 26f) ? 1f : 0f);
        Shape close = Shape.rect(closeX, closeY, 26f, 26f, 13f);
        c.fill(close, Colors.lerp(0x0CFFFFFF, 0x1EFFFFFF, hClose));
        c.icon(Icons.CLOSE, closeX + 13f, closeY + 13f, 12f, Colors.lerp(INK_DIM, INK, hClose));
        if (hClose > 0.5f) {
            cursor = StandardCursors.POINTING_HAND;
        }

        // the list: the launcher account first, then the saved ones
        listTop = panelTop + headH;
        scrollRows = Math.max(0, rows - ROWS_SHOWN);
        float off = scroll.update(dt);
        c.pushClip(panelX - 20f, listTop - 2f, w + 40f, listH + 4f);
        for (int i = 0; i < rows; i++) {
            float ry = listTop + i * ROW_H - off * ROW_H;
            if (ry + ROW_H < listTop - 2f || ry > listTop + listH + 2f) {
                continue;
            }
            boolean launcher = i == 0;
            String name = launcher ? am.originalName() : list.get(i - 1).name();
            boolean active = launcher ? am.originalActive() : am.isActive(name);
            boolean over = live && inside(panelX, ry, w + 12f, ROW_H - 4f) && mouseY >= listTop && mouseY <= listTop + listH;
            float hv = rowHover[Math.min(i, rowHover.length - 1)].update(dt, over ? 1f : 0f);
            Shape row = Shape.rect(panelX, ry, w + 12f, ROW_H - 4f, 12f);
            int fill = active ? 0x16FFFFFF : 0x00FFFFFF;
            c.fill(row, Colors.lerp(fill, 0x1CFFFFFF, hv));
            if (active) {
                c.stroke(row, 1f, Colors.withAlpha(Theme.accent, 90));
            }
            face(c, name, panelX + 9f, ry + 6f, 24f);
            c.text(Fonts.TEXT_BOLD, name, panelX + 44f, ry + 12f, 11.5f, INK);
            String sub = launcher ? Lang.t("Launcher account") : lastUsed(list.get(i - 1).lastUsed());
            c.text(Fonts.TEXT, sub, panelX + 44f, ry + 25f, 9f, INK_FAINT);
            float rx = panelX + w + 12f - 18f;
            if (!launcher && hv > 0.02f) {
                boolean onDelete = over && mouseX >= rx - 12f;
                c.icon(Icons.DELETE, rx, ry + (ROW_H - 4f) * 0.5f, 12f,
                        Colors.alpha(onDelete ? ERROR : INK_DIM, hv));
                rx -= 22f;
            }
            if (active) {
                c.icon(Icons.CHECK_CIRCLE, rx, ry + (ROW_H - 4f) * 0.5f, 13f, Theme.accent);
            }
            if (over) {
                cursor = StandardCursors.POINTING_HAND;
            }
        }
        c.popClip();
        if (scrollRows > 0) {
            float trackH = listH - 8f;
            float knobH = Math.max(16f, trackH * ROWS_SHOWN / rows);
            float ky = listTop + 4f + (trackH - knobH) * (off / scrollRows);
            c.rect(panelX + w + 18f, ky, 2f, knobH, 1f, 0x40FFFFFF);
        }

        // new nickname
        fieldY = listTop + listH + 14f;
        float fieldW = w - 92f;
        float sx = (float) Math.sin(shake * 34f) * shake * 6f;
        Shape box = Shape.rect(panelX + sx, fieldY, fieldW, 34f, 12f);
        c.fill(box, fieldFocused ? 0x1CFFFFFF : 0x10FFFFFF);
        c.stroke(box, 1f, error != null ? Colors.withAlpha(ERROR, 160)
                : fieldFocused ? Colors.withAlpha(Theme.accent, 150) : 0x18FFFFFF);
        float tx = panelX + 12f + sx;
        if (field.length() == 0) {
            c.text(Fonts.TEXT, Lang.t("New nickname"), tx, fieldY + 17f, 11.5f, INK_FAINT);
        }
        c.text(Fonts.TEXT_BOLD, field.toString(), tx, fieldY + 17f, 11.5f, INK);
        if (fieldFocused && (caret % 1.0f) < 0.55f) {
            float cx = tx + (field.length() == 0 ? 0f : Fonts.TEXT_BOLD.width(field.toString(), 11.5f)) + 1f;
            c.rect(cx, fieldY + 10f, 1.5f, 14f, 0.75f, Theme.accent);
        }
        // dice: a random nickname
        float diceX = panelX + fieldW - 30f;
        boolean overDice = live && inside(diceX, fieldY + 4f, 26f, 26f);
        float hd = diceHover.update(dt, overDice ? 1f : 0f);
        c.icon(Icons.REFRESH, diceX + 13f, fieldY + 17f, 12f, Colors.lerp(INK_FAINT, INK, hd));
        // add
        float addX = panelX + fieldW + 8f;
        float addW = w + 12f - fieldW - 8f;
        boolean overAdd = live && inside(addX, fieldY, addW, 34f);
        float hAdd = addHover.update(dt, overAdd ? 1f : 0f);
        Shape add = Shape.rect(addX, fieldY, addW, 34f, 12f);
        c.fill(add, Colors.lerp(Colors.withAlpha(Theme.accent, 200), Theme.accent, hAdd));
        c.textCentered(Fonts.TEXT_BOLD, Lang.t("Play"), addX + addW * 0.5f, fieldY + 17.5f, 11.5f, 0xFF0B0D12);
        if (overDice || overAdd) {
            cursor = StandardCursors.POINTING_HAND;
        } else if (live && inside(panelX, fieldY, fieldW, 34f)) {
            cursor = StandardCursors.IBEAM;
        }
        float noteY = fieldY + 34f + 14f;
        if (error != null) {
            c.text(Fonts.TEXT, error, panelX + 2f, noteY, 9.5f, ERROR);
        } else {
            c.text(Fonts.TEXT, Lang.t("Takes effect on the next world or server"), panelX + 2f, noteY, 9.5f, INK_FAINT);
        }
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
        if (hours < 24L) {
            return Lang.f("%s h ago", hours);
        }
        return Lang.f("%s d ago", hours / 24L);
    }

    private void submit() {
        String name = field.toString().trim();
        if (!AccountManager.validName(name)) {
            error = Lang.t("3 to 16 characters: latin letters, digits and _");
            shake = 1f;
            Sounds.menu(Sfx.SWITCH_OFF);
            return;
        }
        AccountManager.INSTANCE.add(name);
        AccountManager.INSTANCE.login(name);
        field.setLength(0);
        error = null;
        Sounds.menu(Sfx.SWITCH_ON);
    }

    private void openAccounts(boolean open) {
        if (accountsOpen == open) {
            return;
        }
        accountsOpen = open;
        fieldFocused = open;
        error = null;
        caret = 0f;
        Sounds.menu(open ? Sfx.OPEN : Sfx.CLOSE);
    }

    private boolean accountsClick(float mx, float my, int button) {
        AccountManager am = AccountManager.INSTANCE;
        float w = PANEL_W;
        if (inside(closeX, closeY, 26f, 26f)) {
            openAccounts(false);
            return true;
        }
        List<AccountManager.Account> list = am.accounts();
        int rows = list.size() + 1;
        float listH = Math.min(rows, ROWS_SHOWN) * ROW_H;
        if (my >= listTop && my <= listTop + listH && mx >= panelX && mx <= panelX + w + 12f) {
            int i = (int) Math.floor((my - listTop) / ROW_H + scroll.get());
            if (i >= 0 && i < rows) {
                if (i == 0) {
                    am.restoreOriginal();
                    Sounds.menu(Sfx.CLICK);
                } else {
                    String name = list.get(i - 1).name();
                    if (button == 1 || mx >= panelX + w + 12f - 30f) {
                        am.remove(name);
                        Sounds.menu(Sfx.SWITCH_OFF);
                        scroll.target(Math.min(scroll.target(), Math.max(0, rows - 1 - ROWS_SHOWN)));
                    } else {
                        am.login(name);
                        Sounds.menu(Sfx.CLICK);
                    }
                }
                fieldFocused = false;
                return true;
            }
        }
        float fieldW = w - 92f;
        if (inside(panelX + fieldW - 30f, fieldY + 4f, 26f, 26f)) {
            field.setLength(0);
            field.append(am.randomName());
            error = null;
            fieldFocused = true;
            caret = 0f;
            Sounds.menu(Sfx.TICK);
            return true;
        }
        if (inside(panelX, fieldY, fieldW, 34f)) {
            fieldFocused = true;
            caret = 0f;
            return true;
        }
        if (inside(panelX + fieldW + 8f, fieldY, w + 12f - fieldW - 8f, 34f)) {
            submit();
            return true;
        }
        fieldFocused = false;
        return false;
    }

    // ------------------------------------------------------------------ input

    private boolean introRunning() {
        return t < uiStart() + 0.2f;
    }

    private void skipIntro() {
        if (!fast && t < uiStart()) {
            fast = true;
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        Sounds.userInput();
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        mouseX = mx;
        mouseY = my;
        int button = click.button();
        if (introRunning() && t < uiStart()) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (accountsClick(mx, my, button)) {
                return true;
            }
        } else if (button == 0 && hovered >= 0 && hovered < items.size()) {
            activate(items.get(hovered));
            return true;
        }
        if (button == 0) {
            if (inside(guiX, topY - 13f, guiW, 26f)) {
                Sounds.menu(Sfx.OPEN);
                client.setScreen(new aquamarine.aquamarine2.client.ui.clickgui.ClickGuiScreen(this));
                return true;
            }
            if (inside(langX, topY - 13f, 26f, 26f)) {
                Sounds.menu(Sfx.CLICK);
                client.setScreen(new LanguageOptionsScreen(this, client.options, client.getLanguageManager()));
                return true;
            }
            if (inside(accessX, topY - 13f, 26f, 26f)) {
                Sounds.menu(Sfx.CLICK);
                client.setScreen(new AccessibilityOptionsScreen(this, client.options));
                return true;
            }
            if (!accountsOpen && inside(chipX, chipY, chipW, 34f)) {
                openAccounts(true);
                return true;
            }
            if (inside(creditsX, sh - 30f, creditsW, 16f)) {
                Sounds.menu(Sfx.CLICK);
                client.setScreen(new CreditsAndAttributionScreen(this));
                return true;
            }
            if (handOn() && phoneClick(mx, my)) {
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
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
        if (handOn() && overPhone && phone.onList() && verticalAmount != 0) {
            phone.move(verticalAmount > 0 ? -1 : 1);
            Sounds.menu(Sfx.TICK);
            return true;
        }
        if (accountsOpen && scrollRows > 0) {
            float target = scroll.target() - (float) Math.signum(verticalAmount);
            scroll.target(Math.max(0f, Math.min(scrollRows, target)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        Sounds.userInput();
        int key = input.key();
        if (introRunning() && t < uiStart()) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                if (fieldFocused && field.length() > 0) {
                    field.setLength(0);
                    error = null;
                } else {
                    openAccounts(false);
                }
                return true;
            }
            if (fieldFocused) {
                if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                    submit();
                } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
                    if (field.length() > 0) {
                        if (input.hasCtrl()) {
                            field.setLength(0);
                        } else {
                            field.setLength(field.length() - 1);
                        }
                    }
                    error = null;
                    caret = 0f;
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_V) {
                    String clip = client.keyboard.getClipboard();
                    for (char ch : clip.toCharArray()) {
                        type(ch);
                    }
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_A) {
                    field.setLength(0);
                }
                return true;
            }
        }
        if (key == GLFW.GLFW_KEY_ESCAPE && phone.back()) {
            Sounds.menu(Sfx.CLOSE);
            return true;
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
            if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_TAB) {
                focused = focused <= 0 ? items.size() - 1 : focused - 1;
                Sounds.menu(Sfx.TICK);
                return true;
            }
            if ((key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE) && focused >= 0) {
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
        if (field.length() >= 16) {
            shake = 0.5f;
            return;
        }
        if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9' || ch == '_') {
            field.append(ch);
            error = null;
            caret = 0f;
        } else if (ch == ' ') {
            field.append('_');
            caret = 0f;
        } else {
            shake = 0.5f;
            error = Lang.t("3 to 16 characters: latin letters, digits and _");
        }
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        focused = -1;
        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public String toString() {
        return "MainMenuScreen[" + String.format(Locale.ROOT, "%.2f", t) + "]";
    }
}
