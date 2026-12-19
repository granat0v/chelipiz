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
 * Authentic Plants vs. Zombies 1 style main menu: daytime front yard, hand-painted 2D {@code ZOMBIE CLIENT}
 * logo (no 3D icon box), carved bluish-gray stone tombstone with 4 chiseled clickable mode slabs, weathered wood
 * planks for Language &amp; Quit, and the original Browncoat Zombie standing on the right lawn.
 */
public final class PvzTitleScreen extends Screen implements UiLayer {
    private static final int BTN_SINGLE = 0;
    private static final int BTN_MULTI = 1;
    private static final int BTN_ACCOUNTS = 2;
    private static final int BTN_OPTIONS = 3;
    private static final int BTN_LANG = 4;
    private static final int BTN_QUIT = 5;

    // Exact tablet row fractions measured from pvz_tombstone.png horizontal crevices
    private static final float[] SLOT_Y0 = {0.072f, 0.331f, 0.486f, 0.638f};
    private static final float[] SLOT_Y1 = {0.312f, 0.467f, 0.621f, 0.767f};
    private static final float[] SLOT_CY = {0.205f, 0.399f, 0.554f, 0.703f};
    private static final String[] SLOT_LABEL = {
            "ОДИНОЧНАЯ", "СЕТЕВАЯ ИГРА", "АККАУНТЫ", "НАСТРОЙКИ"
    };

    private final PvzZombieRenderer mascot = new PvzZombieRenderer();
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
        float colW = Math.min(308f, Math.max(244f, w * 0.30f));
        float leftX = Math.max(24f, w * 0.045f);
        float colCx = leftX + colW * 0.5f;

        float logoW = Math.min(colW, h * 0.51f);
        float logoH = logoW / Math.max(0.1f, PvzTextures.logoAspect());
        float logoY = Math.max(10f, h * 0.024f);

        float woodH = 34f;
        float bottomPad = 14f;
        float gapToWood = 4f;
        float maxTombH = h - (logoY + logoH - 10f) - woodH - gapToWood - bottomPad;
        float tombH = Math.max(240f, Math.min(410f, maxTombH));
        // slightly stockier than the tall portrait source so Cyrillic fits comfortably like original PvZ 1
        float tombW = Math.min(colW, tombH * 0.72f);
        float tombX = colCx - tombW * 0.5f;
        float tombY = logoY + logoH - 10f;

        float woodGap = 10f;
        float woodTotalW = Math.max(220f, tombW);
        float woodW = (woodTotalW - woodGap) * 0.5f;
        float woodX = colCx - woodTotalW * 0.5f;
        float woodY = tombY + tombH + gapToWood;

        return new Layout(colCx, logoW, logoH, logoY, tombX, tombY, tombW, tombH, woodX, woodY, woodW, woodH, woodGap);
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        PvzTheme.drawBackdrop(c, w, h, age, mx, my, 0.08f);
        Layout L = computeLayout(w, h);

        // 2D hand-painted ZOMBIE CLIENT logo floating cleanly over the upper-left sky/house
        float logoIn = Easing.outCubic(Math.min(1f, age / 0.42f));
        c.pushAlpha(logoIn);
        c.pushTranslate(0f, (1f - logoIn) * -16f);
        PvzTheme.drawPvzLogo(c, L.colCx, L.logoY, L.logoW, age);
        c.popTransform();
        c.popAlpha();

        // classic PvZ 1 carved stone tombstone with 4 clickable tablet slabs
        float tombIn = Easing.outBack(Math.min(1f, Math.max(0f, (age - 0.05f) / 0.48f)));
        c.pushAlpha(Math.min(1f, age / 0.25f));
        c.pushTranslate(0f, (1f - tombIn) * 24f);

        // soft shadow anchoring the stone monument on the porch/lawn
        c.shadow(Shape.rect(L.tombX + L.tombW * 0.08f, L.tombY + L.tombH * 0.86f, L.tombW * 0.84f, 18f, 9f),
                16f, Colors.alpha(0xFF0A140B, 0.48f), true);

        GpuTextureView tomb = PvzTextures.tombstone();
        if (tomb != null) {
            c.image(Shape.rect(L.tombX, L.tombY, L.tombW, L.tombH, 0f), tomb, 0f, 0f, 1f, 1f, 0xFFFFFFFF, false);
        } else {
            Shape fb = Shape.rect(L.tombX, L.tombY, L.tombW, L.tombH, 24f);
            c.gradientV(fb, PvzTheme.STONE_LIGHT, PvzTheme.STONE_DARK);
            c.stroke(fb, 2.5f, PvzTheme.OUTLINE);
        }

        // chiseled clickable labels on the 4 stone tablets (carved dark ink at rest, glowing PvZ cream-yellow on hover)
        float faceX0 = L.tombX + L.tombW * 0.16f;
        float faceW = L.tombW * 0.68f;
        for (int i = 0; i < 4; i++) {
            float sy0 = L.tombY + L.tombH * SLOT_Y0[i];
            float sy1 = L.tombY + L.tombH * SLOT_Y1[i];
            float cy = L.tombY + L.tombH * SLOT_CY[i];
            boolean isHov = PvzTheme.inside(mx, my, faceX0, sy0, faceW, sy1 - sy0);
            hover[i].target(isHov ? 1f : 0f);
            press[i].target(0f);
            float hv = hover[i].update(dt);
            float pr = press[i].update(dt);

            if (hv > 0.02f) {
                c.rect(faceX0 + 4f, sy0 + 4f, faceW - 8f, (sy1 - sy0) - 8f, 4f,
                        Colors.alpha(PvzTheme.PVZ_YELLOW, 0.10f * hv));
            }

            float scale = 1f - pr * 0.04f + hv * 0.045f;
            c.pushScale(L.colCx, cy, scale);
            int txtCol = ColorUtil.lerp(PvzTheme.CARVED_TEXT, PvzTheme.PVZ_YELLOW, hv);
            int shCol = hv > 0.35f ? Colors.alpha(PvzTheme.OUTLINE, 0.92f) : Colors.alpha(0xFFFFFFFF, 0.24f);
            float shOff = hv > 0.35f ? 1.5f : 0.8f;

            if (i == BTN_SINGLE) {
                // stacked like "START / ADVENTURE" in original Plants vs. Zombies 1
                float fs = Math.min(14.5f, faceW * 0.088f);
                c.textCentered(Fonts.BRAND, "ОДИНОЧНАЯ", L.colCx + shOff * 0.7f, cy - fs * 0.62f + shOff, fs, shCol);
                c.textCentered(Fonts.BRAND, "ОДИНОЧНАЯ", L.colCx, cy - fs * 0.62f, fs, txtCol);
                float fs2 = fs * 1.18f;
                c.textCentered(Fonts.BRAND, "ИГРА", L.colCx + shOff * 0.7f, cy + fs * 0.66f + shOff, fs2, shCol);
                c.textCentered(Fonts.BRAND, "ИГРА", L.colCx, cy + fs * 0.66f, fs2, txtCol);
            } else {
                float fs = i == BTN_MULTI ? Math.min(12.2f, faceW * 0.072f) : Math.min(13.8f, faceW * 0.082f);
                c.textCentered(Fonts.BRAND, SLOT_LABEL[i], L.colCx + shOff * 0.7f, cy + shOff, fs, shCol);
                c.textCentered(Fonts.BRAND, SLOT_LABEL[i], L.colCx, cy, fs, txtCol);
            }
            c.popTransform();
        }
        c.popTransform();
        c.popAlpha();

        // two weathered wooden plank buttons right below the tombstone base
        drawAnimatedWood(c, BTN_LANG, L.woodX, L.woodY, L.woodW, L.woodH, "Язык", mx, my, dt, 0, 0.22f);
        drawAnimatedWood(c, BTN_QUIT, L.woodX + L.woodW + L.woodGap, L.woodY, L.woodW, L.woodH, "Выход", mx, my, dt, 2, 0.26f);

        // animated original PvZ 1 Browncoat Zombie standing cleanly on the daytime lawn (click or Space to switch dance)
        float zScale = Math.max(0.86f, Math.min(1.52f, h / 425f));
        float zX = Math.max(L.tombX + L.tombW + 170f, w * 0.72f);
        float zY = h * 0.855f;
        float zIn = Easing.outBack(Math.min(1f, Math.max(0f, (age - 0.12f) / 0.65f)));
        c.pushAlpha(Math.min(1f, age / 0.35f));
        c.pushTranslate((1f - zIn) * 65f, 0f);
        mascot.render(c, zX, zY, zScale, mx, my, dt);
        c.popTransform();
        c.popAlpha();
    }

    private void drawAnimatedWood(Canvas c, int id, float x, float y, float w, float h, String label,
                                  float mx, float my, float dt, int style, float delay) {
        float enter = Easing.outCubic(Math.min(1f, Math.max(0f, (age - delay) / 0.38f)));
        boolean isHov = PvzTheme.inside(mx, my, x, y, w, h);
        hover[id].target(isHov ? 1f : 0f);
        press[id].target(0f);
        c.pushAlpha(enter);
        c.pushTranslate(0f, (1f - enter) * 12f);
        PvzTheme.drawWoodButton(c, x, y, w, h, label, 0, hover[id].update(dt), press[id].update(dt), true, style);
        c.popTransform();
        c.popAlpha();
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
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

        if (PvzTheme.inside(mx, my, L.woodX, L.woodY, L.woodW, L.woodH)) {
            press[BTN_LANG].snap(1f);
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, L.woodX + L.woodW + L.woodGap, L.woodY, L.woodW, L.woodH)) {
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

    private record Layout(float colCx, float logoW, float logoH, float logoY,
                          float tombX, float tombY, float tombW, float tombH,
                          float woodX, float woodY, float woodW, float woodH, float woodGap) {
    }
}
