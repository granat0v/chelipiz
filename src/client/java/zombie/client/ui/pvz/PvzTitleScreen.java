package zombie.client.ui.pvz;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Refined dark-graphite main menu unified with the native {@code ClickGui} aesthetic:
 * staggered reveal choreography, frosted glass navigation cards with sheen sweeps and ripples,
 * minimal brand header with version badge, and the clean floating 3D skull emblem (no nametag).
 */
public final class PvzTitleScreen extends Screen implements UiLayer {
    private static final int BTN_SINGLE = 0;
    private static final int BTN_MULTI = 1;
    private static final int BTN_ACCOUNTS = 2;
    private static final int BTN_OPTIONS = 3;
    private static final int BTN_LANG = 4;
    private static final int BTN_QUIT = 5;

    private static final String[] MAIN_LABELS = {
            "Одиночная игра", "Сетевая игра", "Аккаунты", "Настройки"
    };
    private static final int[] MAIN_ICONS = {
            Icons.PLAY, Icons.GLOBE, Icons.USER, Icons.SETTINGS
    };

    private final PvzZombieRenderer heroSkull = new PvzZombieRenderer();
    private final PvzIntroRenderer intro = new PvzIntroRenderer();
    private final Anim[] hover = new Anim[6];
    private final Anim[] press = new Anim[6];
    private final float[] ripple = new float[6];
    private float age;
    private float postRevealTime;
    private float screenW = 960f;
    private float screenH = 540f;

    public PvzTitleScreen() {
        super(Text.literal("Zombie Client"));
        for (int i = 0; i < hover.length; i++) {
            hover[i] = new Anim(0f, 14f);
            press[i] = new Anim(0f, 19f);
        }
    }

    @Override
    protected void init() {
        if (this.client != null) {
            this.client.updateWindowTitle();
        }
        intro.beginIfFirstTime();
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
    }

    private Layout computeLayout(float w, float h) {
        float btnW = Math.max(248f, Math.min(312f, w * 0.295f));
        float btnH = 44f;
        float gap = 10f;
        float smallH = 36f;
        float headerGap = 36f;

        float colX = Math.max(68f, w * 0.135f);
        float blockH = 54f + headerGap + (btnH + gap) * 4f + 4f + smallH;
        float logoY = Math.max(54f, (h - blockH) * 0.49f);
        float topBtnY = logoY + 54f + headerGap;
        return new Layout(colX, logoY, topBtnY, btnW, btnH, gap, smallH);
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        float cdt = Math.min(Math.max(0f, dt), 0.055f);
        age += cdt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        if (this.client == null || this.client.getOverlay() == null) {
            intro.update(cdt);
        }
        boolean blockingIntro = intro.isOverlayVisible();
        float imx = blockingIntro ? -1000f : mx;
        float imy = blockingIntro ? -1000f : my;

        float rev = intro.revealProgress();
        if (rev > 0.01f) {
            postRevealTime += cdt;
        } else {
            postRevealTime = 0f;
        }

        for (int i = 0; i < ripple.length; i++) {
            ripple[i] = Math.max(0f, ripple[i] - cdt * 1.9f);
        }

        PvzTheme.drawBackdrop(c, w, h, age, imx, imy, 0f);
        Layout L = computeLayout(w, h);

        // Staggered layered entrance for logo & each navigation card
        float logoIn = Easing.outCubic(Math.min(1f, rev * 1.18f));
        c.pushAlpha(Math.max(0.01f, logoIn));
        c.pushTranslate((1f - logoIn) * -16f, 0f);
        PvzTheme.drawZombieLogo(c, L.colX, L.logoY, 1.0f, age);
        c.popTransform();
        c.popAlpha();

        float y = L.topBtnY;
        for (int i = 0; i < 4; i++) {
            float itemRev = Easing.outCubic(Math.min(1f, Math.max(0f, (rev * 0.9f + postRevealTime * 0.9f) - i * 0.09f) * 1.6f));
            boolean isHov = PvzTheme.inside(imx, imy, L.colX, y, L.btnW, L.btnH);
            hover[i].target(isHov ? 1f : 0f);
            press[i].target(0f);

            c.pushAlpha(Math.max(0.01f, itemRev));
            c.pushTranslate((1f - itemRev) * -18f, 0f);
            PvzTheme.drawGlassNavButton(c, L.colX, y, L.btnW, L.btnH, MAIN_LABELS[i], MAIN_ICONS[i],
                    hover[i].update(cdt), press[i].update(cdt), i == BTN_SINGLE, false, age, ripple[i]);
            c.popTransform();
            c.popAlpha();
            y += L.btnH + L.gap;
        }

        y += 4f;
        float halfGap = 10f;
        float smallW = (L.btnW - halfGap) * 0.5f;
        float smallRev = Easing.outCubic(Math.min(1f, Math.max(0f, (rev * 0.9f + postRevealTime * 0.9f) - 0.36f) * 1.6f));
        c.pushAlpha(Math.max(0.01f, smallRev));
        c.pushTranslate((1f - smallRev) * -16f, 0f);

        hover[BTN_LANG].target(PvzTheme.inside(imx, imy, L.colX, y, smallW, L.smallH) ? 1f : 0f);
        press[BTN_LANG].target(0f);
        PvzTheme.drawGlassNavButton(c, L.colX, y, smallW, L.smallH, "Язык", Icons.GLOBE,
                hover[BTN_LANG].update(cdt), press[BTN_LANG].update(cdt), false, false, age, ripple[BTN_LANG]);

        float qx = L.colX + smallW + halfGap;
        hover[BTN_QUIT].target(PvzTheme.inside(imx, imy, qx, y, smallW, L.smallH) ? 1f : 0f);
        press[BTN_QUIT].target(0f);
        PvzTheme.drawGlassNavButton(c, qx, y, smallW, L.smallH, "Выход", Icons.POWER,
                hover[BTN_QUIT].update(cdt), press[BTN_QUIT].update(cdt), false, true, age, ripple[BTN_QUIT]);

        c.popTransform();
        c.popAlpha();

        // Clean floating 3D skull emblem on the right canvas (zero nametag, orbital rings & parallax)
        float skullRev = Easing.outCubic(Math.min(1f, rev * 1.15f));
        float skullScale = Math.max(0.90f, Math.min(1.46f, h / 420f)) * (0.94f + 0.06f * skullRev);
        float skullCx = Math.max(L.colX + L.btnW + 178f, w * 0.72f);
        float skullFootY = h * 0.50f + 126f * skullScale;
        c.pushAlpha(Math.max(0.01f, skullRev));
        heroSkull.render(c, skullCx, skullFootY, skullScale, imx, imy, cdt);
        c.popAlpha();

        // Subtle minimal footer hint (no player nickname)
        float footAlpha = Easing.outCubic(Math.min(1f, Math.max(0f, rev - 0.15f) * 1.4f)) * 0.52f;
        if (footAlpha > 0.01f) {
            c.text(Fonts.TEXT, "R — повторить интро", L.colX, h - 22f, 8.6f, Colors.alpha(PvzTheme.MUTED_TEXT, footAlpha));
            c.textRight(Fonts.TEXT, "Zombie Client", w - 34f, h - 22f, 8.6f, Colors.alpha(PvzTheme.MUTED_TEXT, footAlpha * 0.85f));
        }

        // Full-screen ASCII -> 3D skull medallion intro overlay
        intro.render(c, w, h);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
        }
        if (intro.isOverlayVisible()) {
            if (intro.canSkip()) {
                intro.skip();
            }
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        Layout L = computeLayout(screenW, screenH);
        float y = L.topBtnY;
        for (int i = 0; i < 4; i++) {
            if (PvzTheme.inside(mx, my, L.colX, y, L.btnW, L.btnH)) {
                press[i].snap(1f);
                ripple[i] = 1f;
                if (i == BTN_SINGLE) {
                    this.client.setScreen(new PvzSelectWorldScreen(this));
                } else if (i == BTN_MULTI) {
                    this.client.setScreen(new PvzMultiplayerScreen(this));
                } else if (i == BTN_ACCOUNTS) {
                    this.client.setScreen(new PvzAccountsScreen(this));
                } else {
                    this.client.setScreen(new OptionsScreen(this, this.client.options));
                }
                return true;
            }
            y += L.btnH + L.gap;
        }

        y += 4f;
        float halfGap = 10f;
        float smallW = (L.btnW - halfGap) * 0.5f;
        if (PvzTheme.inside(mx, my, L.colX, y, smallW, L.smallH)) {
            press[BTN_LANG].snap(1f);
            ripple[BTN_LANG] = 1f;
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, L.colX + smallW + halfGap, y, smallW, L.smallH)) {
            press[BTN_QUIT].snap(1f);
            ripple[BTN_QUIT] = 1f;
            this.client.scheduleStop();
            return true;
        }

        if (heroSkull.onClick(mx, my)) {
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (intro.isOverlayVisible() && (input.key() == GLFW.GLFW_KEY_SPACE || input.key() == GLFW.GLFW_KEY_ESCAPE
                || input.key() == GLFW.GLFW_KEY_ENTER)) {
            if (intro.canSkip()) {
                intro.skip();
            }
            return true;
        }
        if (input.key() == GLFW.GLFW_KEY_R && this.client != null) {
            postRevealTime = 0f;
            intro.restart();
            return true;
        }
        return super.keyPressed(input);
    }

    public static boolean isVanillaMainScreen(Screen s) {
        return s != null && (s.getClass() == SelectWorldScreen.class || s.getClass() == MultiplayerScreen.class);
    }

    private record Layout(float colX, float logoY, float topBtnY, float btnW, float btnH, float gap, float smallH) {
    }
}
