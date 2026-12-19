package zombie.client.ui.pvz;

import net.minecraft.client.MinecraftClient;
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
import zombie.client.account.AccountManager;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.render.UiLayer;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Full Plants vs. Zombies style main menu: twilight lawn backdrop, floating Zombie Client emblem + wooden signboard,
 * carved tombstone buttons on the left, and the dynamic dancing PvZ zombie with the active player nickname on the
 * right.
 */
public final class PvzTitleScreen extends Screen implements UiLayer {
    private static final int BTN_SINGLE = 0;
    private static final int BTN_MULTI = 1;
    private static final int BTN_ACCOUNTS = 2;
    private static final int BTN_OPTIONS = 3;
    private static final int BTN_LANG = 4;
    private static final int BTN_QUIT = 5;
    private static final int BTN_DANCE = 6;

    private final PvzZombieRenderer mascot = new PvzZombieRenderer();
    private final Anim[] hover = new Anim[7];
    private final Anim[] press = new Anim[7];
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

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        screenW = w;
        screenH = h;

        PvzTheme.drawBackdrop(c, w, h, age, mx, my, 0.14f);

        // layout proportions tailored for 960x540 logical screen (scales smoothly up to 4K)
        float leftX = Math.max(28f, w * 0.065f);
        float menuW = Math.min(340f, Math.max(255f, w * 0.35f));
        float logoY = Math.max(28f, h * 0.095f);

        // soft warm daylight wash behind the left menu so text pops over the sunny house without cutting the sky
        c.gradientH(Shape.rect(0f, 0f, leftX + menuW + 170f, h, 0f),
                Colors.alpha(0xFF0B180E, 0.28f), Colors.alpha(0xFF0B180E, 0.0f));

        // header entrance animation
        float logoIn = Easing.outCubic(Math.min(1f, age / 0.45f));
        c.pushAlpha(logoIn);
        c.pushTranslate(0f, (1f - logoIn) * -18f);
        PvzTheme.drawMainLogo(c, leftX, logoY, menuW, age);
        c.popTransform();
        c.popAlpha();

        // tombstone action column
        float btnY = logoY + 84f;
        float bigH = 54f;
        float medH = 44f;
        float gap = 11f;
        String activeName = AccountManager.INSTANCE.currentName();

        drawAnimatedTombstone(c, BTN_SINGLE, leftX, btnY, menuW, bigH, "Одиночная игра", "Выживание и свои миры",
                Icons.PLAY, mx, my, dt, true, null, 0.06f);
        btnY += bigH + gap;

        drawAnimatedTombstone(c, BTN_MULTI, leftX, btnY, menuW, medH, "Сетевая игра", "Серверы и онлайн",
                Icons.SERVER, mx, my, dt, false, null, 0.12f);
        btnY += medH + gap;

        drawAnimatedTombstone(c, BTN_ACCOUNTS, leftX, btnY, menuW, medH, "Аккаунты",
                "Активен: " + (activeName.isEmpty() ? "—" : activeName),
                Icons.USER, mx, my, dt, false, "PvZ", 0.18f);
        btnY += medH + gap;

        drawAnimatedTombstone(c, BTN_OPTIONS, leftX, btnY, menuW, medH, "Настройки", "Графика, звук и управление",
                Icons.SETTINGS, mx, my, dt, false, null, 0.24f);
        btnY += medH + gap + 4f;

        // compact bottom wooden row: Language + Quit
        float halfW = (menuW - 10f) * 0.5f;
        drawAnimatedWood(c, BTN_LANG, leftX, btnY, halfW, 34f, "Язык", Icons.GLOBE, mx, my, dt, 0, 0.30f);
        drawAnimatedWood(c, BTN_QUIT, leftX + halfW + 10f, btnY, halfW, 34f, "Выход", Icons.POWER, mx, my, dt, 2, 0.34f);

        // animated original PvZ 1 Browncoat Zombie standing directly on the daytime lawn
        float zScale = Math.max(0.84f, Math.min(1.48f, h / 430f));
        float zX = Math.max(leftX + menuW + 140f, w * 0.72f);
        float zY = h * 0.835f;
        float zIn = Easing.outBack(Math.min(1f, Math.max(0f, (age - 0.12f) / 0.65f)));
        c.pushAlpha(Math.min(1f, age / 0.35f));
        c.pushTranslate((1f - zIn) * 65f, 0f);
        mascot.render(c, zX, zY, zScale, mx, my, dt);

        // dance toggle button neatly planted below the zombie (stays above bottom status bar)
        float dW = 148f;
        float dH = 26f;
        float dX = zX - dW * 0.5f;
        float dY = Math.min(h - 56f, zY + 12f);
        drawAnimatedWood(c, BTN_DANCE, dX, dY, dW, dH, "Сменить танец", Icons.MUSIC, mx, my, dt, 3, 0.38f);
        c.popTransform();
        c.popAlpha();

        // bottom status bar
        float barH = 24f;
        c.rect(0f, h - barH, w, barH, 0f, Colors.alpha(0xFF0A140D, 0.72f));
        c.rect(0f, h - barH, w, 1.2f, 0f, Colors.alpha(PvzTheme.GRASS_BRIGHT, 0.28f));
        c.text(Fonts.TEXT_BOLD, "Zombie Client 1.21.11  |  Fabric", 16f, h - barH * 0.5f, 8.8f, PvzTheme.MUTED_TEXT);
        c.textRight(Fonts.TEXT_BOLD, "Нажми на зомби, чтобы он сменил танец!", w - 16f, h - barH * 0.5f, 8.8f,
                Colors.alpha(PvzTheme.GOLD, 0.86f));
    }

    private void drawAnimatedTombstone(Canvas c, int id, float x, float y, float w, float h, String label,
                                       String sub, int icon, float mx, float my, float dt, boolean primary,
                                       String badge, float delay) {
        float enter = Easing.outBack(Math.min(1f, Math.max(0f, (age - delay) / 0.45f)));
        boolean isHov = PvzTheme.inside(mx, my, x, y, w, h);
        hover[id].target(isHov ? 1f : 0f);
        press[id].target(0f);
        c.pushAlpha(Math.min(1f, Math.max(0f, (age - delay) / 0.25f)));
        c.pushTranslate((1f - enter) * -36f, 0f);
        PvzTheme.drawTombstoneButton(c, x, y, w, h, label, sub, icon, hover[id].update(dt), press[id].update(dt),
                true, primary, badge);
        c.popTransform();
        c.popAlpha();
    }

    private void drawAnimatedWood(Canvas c, int id, float x, float y, float w, float h, String label, int icon,
                                  float mx, float my, float dt, int style, float delay) {
        float enter = Easing.outCubic(Math.min(1f, Math.max(0f, (age - delay) / 0.4f)));
        boolean isHov = PvzTheme.inside(mx, my, x, y, w, h);
        hover[id].target(isHov ? 1f : 0f);
        press[id].target(0f);
        c.pushAlpha(enter);
        c.pushTranslate(0f, (1f - enter) * 14f);
        PvzTheme.drawWoodButton(c, x, y, w, h, label, icon, hover[id].update(dt), press[id].update(dt), true, style);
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

        float leftX = Math.max(28f, screenW * 0.065f);
        float menuW = Math.min(340f, Math.max(255f, screenW * 0.35f));
        float btnY = Math.max(28f, screenH * 0.095f) + 84f;
        float bigH = 54f, medH = 44f, gap = 11f;

        if (PvzTheme.inside(mx, my, leftX, btnY, menuW, bigH)) {
            press[BTN_SINGLE].snap(1f);
            this.client.setScreen(new PvzSelectWorldScreen(this));
            return true;
        }
        btnY += bigH + gap;
        if (PvzTheme.inside(mx, my, leftX, btnY, menuW, medH)) {
            press[BTN_MULTI].snap(1f);
            this.client.setScreen(new PvzMultiplayerScreen(this));
            return true;
        }
        btnY += medH + gap;
        if (PvzTheme.inside(mx, my, leftX, btnY, menuW, medH)) {
            press[BTN_ACCOUNTS].snap(1f);
            this.client.setScreen(new PvzAccountsScreen(this));
            return true;
        }
        btnY += medH + gap;
        if (PvzTheme.inside(mx, my, leftX, btnY, menuW, medH)) {
            press[BTN_OPTIONS].snap(1f);
            this.client.setScreen(new OptionsScreen(this, this.client.options));
            return true;
        }
        btnY += medH + gap + 4f;
        float halfW = (menuW - 10f) * 0.5f;
        if (PvzTheme.inside(mx, my, leftX, btnY, halfW, 34f)) {
            press[BTN_LANG].snap(1f);
            this.client.setScreen(new LanguageOptionsScreen(this, this.client.options, this.client.getLanguageManager()));
            return true;
        }
        if (PvzTheme.inside(mx, my, leftX + halfW + 10f, btnY, halfW, 34f)) {
            press[BTN_QUIT].snap(1f);
            this.client.scheduleStop();
            return true;
        }

        float zX = Math.max(leftX + menuW + 140f, screenW * 0.72f);
        float zY = screenH * 0.835f;
        float dW = 148f, dH = 26f;
        float dX = zX - dW * 0.5f;
        float dY = Math.min(screenH - 56f, zY + 12f);
        if (PvzTheme.inside(mx, my, dX, dY, dW, dH)) {
            press[BTN_DANCE].snap(1f);
            mascot.nextDance();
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
}
