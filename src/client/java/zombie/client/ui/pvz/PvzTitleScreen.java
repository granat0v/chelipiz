package zombie.client.ui.pvz;

import com.mojang.blaze3d.textures.GpuTextureView;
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
import zombie.client.fxutil.ColorUtil;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Cohesive Plants vs. Zombies 1 main menu: daytime backyard lawn, carved granite tombstone planted directly on
 * the grass (all 6 actions chiseled cleanly onto the stone itself, including Language &amp; Quit on the base step),
 * matching {@code Underdog} / {@code Balsamiq Sans} typography, cinematic {@link PvzIntroRenderer} on first entry,
 * and the original Browncoat Zombie walking out onto the lawn beside the stone.
 */
public final class PvzTitleScreen extends Screen implements UiLayer {
    private static final int BTN_SINGLE = 0;
    private static final int BTN_MULTI = 1;
    private static final int BTN_ACCOUNTS = 2;
    private static final int BTN_OPTIONS = 3;
    private static final int BTN_LANG = 4;
    private static final int BTN_QUIT = 5;

    // Exact tablet row fractions measured from pvz_tombstone.png
    private static final float[] SLOT_Y0 = {0.072f, 0.331f, 0.486f, 0.638f};
    private static final float[] SLOT_Y1 = {0.312f, 0.467f, 0.621f, 0.767f};
    private static final float[] SLOT_CY = {0.205f, 0.399f, 0.554f, 0.703f};
    private static final String[] SLOT_LABEL = {
            "ОДИНОЧНАЯ", "СЕТЕВАЯ ИГРА", "АККАУНТЫ", "НАСТРОЙКИ"
    };

    // Base stone pedestal step for Language (left) & Quit (right) — keeps tombstone seated directly on the grass!
    private static final float BASE_Y0 = 0.855f;
    private static final float BASE_Y1 = 0.962f;
    private static final float BASE_CY = 0.903f;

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
        // tombstone planted squarely onto the lower-left lawn grass (shifted slightly right so title clears the roof)
        float tombH = Math.max(300f, Math.min(460f, h * 0.785f));
        float tombW = Math.min(340f, tombH * 0.72f);
        float tombX = Math.max(92f, w * 0.175f);
        // base pedestal sinks softly into the lush foreground grass rim
        float tombY = h * 0.955f - tombH;
        float colCx = tombX + tombW * 0.5f;
        float titleY = Math.max(28f, tombY - 26f);
        return new Layout(colCx, titleY, tombX, tombY, tombW, tombH);
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        // Hold the intro at frame 0 until Minecraft's SplashOverlay fully dismisses
        if (this.client == null || this.client.getOverlay() == null) {
            intro.update(dt);
        }
        boolean blockingIntro = intro.isOverlayVisible();
        float imx = blockingIntro ? -1000f : mx;
        float imy = blockingIntro ? -1000f : my;

        PvzTheme.drawBackdrop(c, w, h, age, imx, imy, 0.06f);
        Layout L = computeLayout(w, h);

        // clean carved title floating softly above the stone monument (zero bulky PNG box)
        float bob = (float) Math.sin(age * 1.9f) * 2.0f;
        float titleSize = Math.max(19f, Math.min(25f, L.tombW * 0.078f));
        c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", L.colCx + 2.0f, L.titleY + bob + 2.2f, titleSize,
                Colors.alpha(PvzTheme.OUTLINE, 0.90f));
        c.textCentered(Fonts.PVZ_TITLE, "ZOMBIE CLIENT", L.colCx, L.titleY + bob, titleSize, PvzTheme.PVZ_YELLOW);

        // wide soft contact shadow rooting the tombstone firmly on the green grass
        c.shadow(Shape.rect(L.tombX - 8f, L.tombY + L.tombH - 22f, L.tombW + 16f, 24f, 12f),
                18f, Colors.alpha(0xFF0A1D08, 0.65f), false);

        GpuTextureView tomb = PvzTextures.tombstone();
        if (tomb != null) {
            c.image(Shape.rect(L.tombX, L.tombY, L.tombW, L.tombH, 0f), tomb, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            Shape fb = Shape.rect(L.tombX, L.tombY, L.tombW, L.tombH, 24f);
            c.gradientV(fb, PvzTheme.STONE_LIGHT, PvzTheme.STONE_DARK);
            c.stroke(fb, 2.5f, PvzTheme.OUTLINE);
        }

        // subtle dark grass blades anchoring the left & right corners of the stone base into the lawn
        c.rect(L.tombX + 6f, L.tombY + L.tombH - 5f, L.tombW - 12f, 6f, 3f, Colors.alpha(0xFF1A4B11, 0.42f));

        // 4 main chiseled stone tablets
        float faceX0 = L.tombX + L.tombW * 0.16f;
        float faceW = L.tombW * 0.68f;
        for (int i = 0; i < 4; i++) {
            float sy0 = L.tombY + L.tombH * SLOT_Y0[i];
            float sy1 = L.tombY + L.tombH * SLOT_Y1[i];
            float cy = L.tombY + L.tombH * SLOT_CY[i];
            boolean isHov = PvzTheme.inside(imx, imy, faceX0, sy0, faceW, sy1 - sy0);
            hover[i].target(isHov ? 1f : 0f);
            press[i].target(0f);
            float hv = hover[i].update(dt);
            float pr = press[i].update(dt);

            if (hv > 0.02f) {
                c.rect(faceX0 + 4f, sy0 + 4f, faceW - 8f, (sy1 - sy0) - 8f, 4f,
                        Colors.alpha(PvzTheme.PVZ_YELLOW, 0.12f * hv));
            }

            float scale = 1f - pr * 0.045f + hv * 0.055f;
            c.pushScale(L.colCx, cy, scale);
            int txtCol = ColorUtil.lerp(PvzTheme.CARVED_TEXT, PvzTheme.PVZ_YELLOW, hv);
            int shCol = hv > 0.35f ? Colors.alpha(PvzTheme.OUTLINE, 0.94f) : Colors.alpha(0xFFFFFFFF, 0.20f);
            float shOff = hv > 0.35f ? 1.6f : 0.75f;

            if (i == BTN_SINGLE) {
                float fs = Math.min(18.0f, faceW * 0.098f);
                c.textCentered(Fonts.PVZ_TITLE, "ОДИНОЧНАЯ", L.colCx + shOff * 0.7f, cy - fs * 0.62f + shOff, fs, shCol);
                c.textCentered(Fonts.PVZ_TITLE, "ОДИНОЧНАЯ", L.colCx, cy - fs * 0.62f, fs, txtCol);
                float fs2 = fs * 1.18f;
                c.textCentered(Fonts.PVZ_TITLE, "ИГРА", L.colCx + shOff * 0.7f, cy + fs * 0.62f + shOff, fs2, shCol);
                c.textCentered(Fonts.PVZ_TITLE, "ИГРА", L.colCx, cy + fs * 0.62f, fs2, txtCol);
            } else {
                float fs = i == BTN_MULTI ? Math.min(16.0f, faceW * 0.086f) : Math.min(17.5f, faceW * 0.094f);
                c.textCentered(Fonts.PVZ_TITLE, SLOT_LABEL[i], L.colCx + shOff * 0.7f, cy + shOff, fs, shCol);
                c.textCentered(Fonts.PVZ_TITLE, SLOT_LABEL[i], L.colCx, cy, fs, txtCol);
            }
            c.popTransform();
        }

        // Language & Quit carved right onto the wide bottom stone step (keeps everything homogeneous & grounded!)
        float by0 = L.tombY + L.tombH * BASE_Y0;
        float by1 = L.tombY + L.tombH * BASE_Y1;
        float bcy = L.tombY + L.tombH * BASE_CY;
        float baseLeftX = L.tombX + L.tombW * 0.10f;
        float baseW = L.tombW * 0.80f;
        float halfBase = baseW * 0.5f;

        // subtle carved notch dividing the two pedestal actions
        c.rect(L.colCx - 0.8f, by0 + 10f, 1.6f, (by1 - by0) - 20f, 0.8f, Colors.alpha(PvzTheme.OUTLINE, 0.42f));

        drawPedestalAction(c, BTN_LANG, baseLeftX, by0, halfBase, by1 - by0, bcy, "Язык",
                imx, imy, dt, PvzTheme.PVZ_YELLOW);
        drawPedestalAction(c, BTN_QUIT, baseLeftX + halfBase, by0, halfBase, by1 - by0, bcy, "Выход",
                imx, imy, dt, 0xFFFF968E);

        // animated original PvZ 1 Browncoat Zombie walking out from the right after the intro clears
        float walk = intro.zombieWalkProgress();
        float walkEase = Easing.outCubic(walk);
        float zScale = Math.max(0.86f, Math.min(1.52f, h / 425f));
        float zX = Math.max(L.tombX + L.tombW + 170f, w * 0.72f);
        float zY = h * 0.86f;
        float walkOffsetX = (1f - walkEase) * (w * 0.36f);
        float walkHop = walk < 0.99f ? Math.abs((float) Math.sin(walk * Math.PI * 5f)) * 12f : 0f;

        if (walk > 0.01f) {
            c.pushAlpha(Math.min(1f, walk * 2.2f));
            c.pushTranslate(walkOffsetX, -walkHop);
            mascot.render(c, zX, zY, zScale, imx - walkOffsetX, imy + walkHop, dt);
            c.popTransform();
            c.popAlpha();
        }

        // lingering ash fading out gently over the sunny lawn right after the hand yanks the logo away
        if (!blockingIntro && age < 2.2f) {
            float linger = Math.max(0f, 1f - age / 2.2f) * 0.35f;
            PvzIntroRenderer.drawFallingAsh(c, w, h, age, linger, 0.8f);
        }

        // full-screen cinematic intro overlay (ASCII -> 3D spin -> ash -> zombie hand grabs logo -> reveal)
        intro.render(c, w, h);
    }

    private void drawPedestalAction(Canvas c, int id, float x, float y, float w, float h, float cy,
                                    String label, float mx, float my, float dt, int hoverCol) {
        boolean isHov = PvzTheme.inside(mx, my, x, y, w, h);
        hover[id].target(isHov ? 1f : 0f);
        press[id].target(0f);
        float hv = hover[id].update(dt);
        float pr = press[id].update(dt);
        float cx = x + w * 0.5f;
        c.pushScale(cx, cy, 1f - pr * 0.05f + hv * 0.06f);
        float fs = Math.min(13.2f, w * 0.115f);
        int txtCol = ColorUtil.lerp(0xFF14181F, hoverCol, hv);
        int shCol = hv > 0.35f ? Colors.alpha(PvzTheme.OUTLINE, 0.90f) : Colors.alpha(0xFFDCE4EF, 0.38f);
        float shOff = hv > 0.35f ? 1.3f : 0.8f;
        c.textCentered(Fonts.PVZ_UI, label, cx + shOff * 0.6f, cy + shOff, fs, shCol);
        c.textCentered(Fonts.PVZ_UI, label, cx, cy, fs, txtCol);
        c.popTransform();
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
        }
        if (intro.isOverlayVisible()) {
            intro.skip();
            return true;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        Layout L = computeLayout(screenW, screenH);
        float faceX0 = L.tombX + L.tombW * 0.16f;
        float faceW = L.tombW * 0.68f;

        for (int i = 0; i < 4; i++) {
            float sy0 = L.tombY + L.tombH * SLOT_Y0[i];
            float sy1 = L.tombY + L.tombH * SLOT_Y1[i];
            if (PvzTheme.inside(mx, my, faceX0, sy0, faceW, sy1 - sy0)) {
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
        }

        float by0 = L.tombY + L.tombH * BASE_Y0;
        float by1 = L.tombY + L.tombH * BASE_Y1;
        float baseLeftX = L.tombX + L.tombW * 0.10f;
        float halfBase = L.tombW * 0.40f;
        if (PvzTheme.inside(mx, my, baseLeftX, by0, halfBase, by1 - by0)) {
            press[BTN_LANG].snap(1f);
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, baseLeftX + halfBase, by0, halfBase, by1 - by0)) {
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
            intro.skip();
            return true;
        }
        if (input.key() == GLFW.GLFW_KEY_R && this.client != null) {
            intro.restart();
            return true;
        }
        if (input.key() == GLFW.GLFW_KEY_SPACE && this.client != null) {
            mascot.nextDance();
            return true;
        }
        return super.keyPressed(input);
    }

    /** Convenience helper so redirects know which vanilla screen class belongs to singleplayer/multiplayer. */
    public static boolean isVanillaMainScreen(Screen s) {
        return s != null && (s.getClass() == SelectWorldScreen.class || s.getClass() == MultiplayerScreen.class);
    }

    private record Layout(float colCx, float titleY, float tombX, float tombY, float tombW, float tombH) {
    }
}
