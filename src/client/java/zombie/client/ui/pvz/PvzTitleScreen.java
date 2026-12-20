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
import zombie.client.render.font.Icons;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Clean, modern main menu unified with the native {@code ClickGui} aesthetic:
 * deep dark-graphite backdrop, translucent glass navigation cards with {@code NT Somic} & {@code MingCute} icons,
 * crisp {@code Unbounded Medium} brand header, and the floating metallic 3D skull ({@code image-3}) on the right.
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
        float btnW = Math.max(240f, Math.min(300f, w * 0.29f));
        float btnH = 42f;
        float gap = 10f;
        float smallH = 34f;
        float headerGap = 32f;

        float colX = Math.max(72f, w * 0.14f);
        float blockH = 46f + headerGap + (btnH + gap) * 4f + 4f + smallH;
        float logoY = Math.max(58f, (h - blockH) * 0.50f);
        float topBtnY = logoY + 46f + headerGap;
        return new Layout(colX, logoY, topBtnY, btnW, btnH, gap, smallH);
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        if (this.client == null || this.client.getOverlay() == null) {
            intro.update(dt);
        }
        boolean blockingIntro = intro.isOverlayVisible();
        float imx = blockingIntro ? -1000f : mx;
        float imy = blockingIntro ? -1000f : my;

        PvzTheme.drawBackdrop(c, w, h, age, imx, imy, 0f);
        Layout L = computeLayout(w, h);

        // Subtle entrance slide/fade after the 3D skull intro dissolves
        float rev = Easing.outCubic(intro.revealProgress());
        float slideX = (1f - rev) * -14f;
        c.pushAlpha(Math.max(0.01f, rev));
        c.pushTranslate(slideX, 0f);

        PvzTheme.drawZombieLogo(c, L.colX, L.logoY, 1.0f);

        float y = L.topBtnY;
        for (int i = 0; i < 4; i++) {
            boolean isHov = PvzTheme.inside(imx, imy, L.colX, y, L.btnW, L.btnH);
            hover[i].target(isHov ? 1f : 0f);
            press[i].target(0f);
            PvzTheme.drawGlassNavButton(c, L.colX, y, L.btnW, L.btnH, MAIN_LABELS[i], MAIN_ICONS[i],
                    hover[i].update(dt), press[i].update(dt), i == BTN_SINGLE, false);
            y += L.btnH + L.gap;
        }

        y += 4f;
        float halfGap = 10f;
        float smallW = (L.btnW - halfGap) * 0.5f;
        hover[BTN_LANG].target(PvzTheme.inside(imx, imy, L.colX, y, smallW, L.smallH) ? 1f : 0f);
        press[BTN_LANG].target(0f);
        PvzTheme.drawGlassNavButton(c, L.colX, y, smallW, L.smallH, "Язык", Icons.GLOBE,
                hover[BTN_LANG].update(dt), press[BTN_LANG].update(dt), false, false);

        float qx = L.colX + smallW + halfGap;
        hover[BTN_QUIT].target(PvzTheme.inside(imx, imy, qx, y, smallW, L.smallH) ? 1f : 0f);
        press[BTN_QUIT].target(0f);
        PvzTheme.drawGlassNavButton(c, qx, y, smallW, L.smallH, "Выход", Icons.POWER,
                hover[BTN_QUIT].update(dt), press[BTN_QUIT].update(dt), false, true);

        c.popTransform();
        c.popAlpha();

        // Floating metallic 3D skull (image-3) on the open right canvas + Minecraft nametag
        float skullScale = Math.max(0.88f, Math.min(1.42f, h / 430f));
        float skullCx = Math.max(L.colX + L.btnW + 170f, w * 0.72f);
        float skullFootY = h * 0.50f + 125f * skullScale;
        heroSkull.render(c, skullCx, skullFootY, skullScale, imx, imy, dt);

        // Full-screen ASCII -> 3D skull intro sequence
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
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, L.colX + smallW + halfGap, y, smallW, L.smallH)) {
            press[BTN_QUIT].snap(1f);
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
