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
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Clean, fast, zero-slop Plants vs. Zombies 1 main menu:
 * geometric sunny lawn with drifting clouds, bold clean {@code ZOMBIE CLIENT} wordmark,
 * authentic in-ground buttons planted directly in the dirt/grass (no giant stone tombstone!),
 * full lag-free entrance animation (ASCII -> 3D spin -> hand grab -> pull out -> sprouting buttons + calm zombie),
 * and our crisp inked Browncoat Zombie standing calmly on the right with a Minecraft-style nametag.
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

    private final PvzZombieRenderer mascot = new PvzZombieRenderer();
    private final PvzIntroRenderer intro = new PvzIntroRenderer();
    private final Anim[] hover = new Anim[6];
    private final Anim[] press = new Anim[6];
    private float age;
    private float screenW = 960f;
    private float screenH = 540f;

    public PvzTitleScreen() {
        super(Text.literal("Zombie Client"));
        for (int i = 0; i < hover.length; i++) {
            hover[i] = new Anim(0f, 15f);
            press[i] = new Anim(0f, 20f);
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
        // Left column planted cleanly onto the sunny checkered lawn
        float btnW = Math.max(220f, Math.min(284f, w * 0.275f));
        float mainH = 44f;
        float rowH = 38f;
        float gap = 17f; // room for each button's dirt mound & grass blades underneath!
        float smallH = 31f;

        float colX = Math.max(88f, w * 0.175f);
        float colCx = colX + btnW * 0.5f;

        float totalH = mainH + gap + (rowH + gap) * 3f + smallH;
        float topBtnY = Math.max(h * 0.34f, h * 0.89f - totalH);
        float logoY = Math.max(46f, topBtnY - 94f);
        return new Layout(colX, colCx, logoY, topBtnY, btnW, mainH, rowH, gap, smallH);
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        // Hold intro cleanly at frame 0 until SplashOverlay finishes dismissing
        if (this.client == null || this.client.getOverlay() == null) {
            intro.update(dt);
        }
        boolean blockingIntro = intro.isOverlayVisible();
        float imx = blockingIntro ? -1000f : mx;
        float imy = blockingIntro ? -1000f : my;

        PvzTheme.drawBackdrop(c, w, h, age, imx, imy, 0.04f);
        Layout L = computeLayout(w, h);

        // Clean bold extruded wordmark seated cleanly in the open blue sky
        float logoGrow = Math.min(1f, intro.buttonGrow(0) * 1.15f);
        if (logoGrow > 0.02f) {
            float lScale = Math.max(0.76f, Math.min(1.06f, L.btnW / 260f)) * (0.85f + 0.15f * logoGrow);
            c.pushAlpha(Math.min(1f, logoGrow * 1.4f));
            PvzTheme.drawZombieLogo(c, L.colCx, L.logoY, lScale, age);
            c.popAlpha();
        }

        // 4 main PvZ buttons planted directly in the grass & dirt (sprout up staggered after hand exits)
        float y = L.topBtnY;
        for (int i = 0; i < 4; i++) {
            float bh = i == BTN_SINGLE ? L.mainH : L.rowH;
            boolean isHov = PvzTheme.inside(imx, imy, L.colX, y, L.btnW, bh);
            hover[i].target(isHov ? 1f : 0f);
            press[i].target(0f);
            PvzTheme.drawGroundButton(c, L.colX, y, L.btnW, bh, MAIN_LABELS[i],
                    hover[i].update(dt), press[i].update(dt), intro.buttonGrow(i), i == BTN_SINGLE, false);
            y += bh + L.gap;
        }

        // Compact secondary row planted right beside each other in the lawn: Language | Quit
        float halfGap = 16f;
        float smallW = (L.btnW - halfGap) * 0.5f;
        boolean hLang = PvzTheme.inside(imx, imy, L.colX, y, smallW, L.smallH);
        hover[BTN_LANG].target(hLang ? 1f : 0f);
        press[BTN_LANG].target(0f);
        PvzTheme.drawGroundButton(c, L.colX, y, smallW, L.smallH, "Язык",
                hover[BTN_LANG].update(dt), press[BTN_LANG].update(dt), intro.buttonGrow(4), false, false);

        float qx = L.colX + smallW + halfGap;
        boolean hQuit = PvzTheme.inside(imx, imy, qx, y, smallW, L.smallH);
        hover[BTN_QUIT].target(hQuit ? 1f : 0f);
        press[BTN_QUIT].target(0f);
        PvzTheme.drawGroundButton(c, qx, y, smallW, L.smallH, "Выход",
                hover[BTN_QUIT].update(dt), press[BTN_QUIT].update(dt), intro.buttonGrow(5), false, true);

        // Calm, sharp original PvZ 1 Browncoat Zombie walking in smoothly from the right edge
        float walk = intro.zombieWalkProgress();
        float walkEase = Easing.outCubic(walk);
        float zScale = Math.max(0.88f, Math.min(1.48f, h / 425f));
        float zX = Math.max(L.colX + L.btnW + 170f, w * 0.72f);
        float zY = h * 0.87f;
        float walkOffsetX = (1f - walkEase) * (w * 0.34f);

        if (walk > 0.01f) {
            c.pushAlpha(Math.min(1f, walk * 2.5f));
            c.pushTranslate(walkOffsetX, 0f);
            mascot.render(c, zX, zY, zScale, imx - walkOffsetX, imy, dt);
            c.popTransform();
            c.popAlpha();
        }

        // Full-screen entrance sequence (fast 22-line ASCII -> 3D spin -> hand lunge -> visible grab -> pull out)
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
            float bh = i == BTN_SINGLE ? L.mainH : L.rowH;
            if (PvzTheme.inside(mx, my, L.colX, y, L.btnW, bh)) {
                press[i].snap(1f);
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
            y += bh + L.gap;
        }

        float halfGap = 16f;
        float smallW = (L.btnW - halfGap) * 0.5f;
        if (PvzTheme.inside(mx, my, L.colX, y, smallW, L.smallH)) {
            press[BTN_LANG].snap(1f);
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, L.colX + smallW + halfGap, y, smallW, L.smallH)) {
            press[BTN_QUIT].snap(1f);
            this.client.scheduleStop();
            return true;
        }

        if (mascot.onClick(mx, my)) {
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
            intro.restart();
            return true;
        }
        return super.keyPressed(input);
    }

    public static boolean isVanillaMainScreen(Screen s) {
        return s != null && (s.getClass() == SelectWorldScreen.class || s.getClass() == MultiplayerScreen.class);
    }

    private record Layout(float colX, float colCx, float logoY, float topBtnY, float btnW,
                          float mainH, float rowH, float gap, float smallH) {
    }
}
