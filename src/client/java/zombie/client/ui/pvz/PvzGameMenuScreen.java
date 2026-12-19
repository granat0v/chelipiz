package zombie.client.ui.pvz;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.OpenToLanScreen;
import net.minecraft.client.gui.screen.StatsScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Plants vs. Zombies style in-game pause menu replacing {@code GameMenuScreen}, preserving every vanilla action
 * (resume, advancements, stats, options, open to LAN, disconnect / save and quit).
 */
public final class PvzGameMenuScreen extends Screen implements UiLayer {
    private final Anim[] hover = new Anim[6];
    private float age;
    private float screenW = 960f;
    private float screenH = 540f;
    private float panelX, panelY, panelW, panelH;

    public PvzGameMenuScreen() {
        super(Text.literal("Пауза"));
        for (int i = 0; i < hover.length; i++) {
            hover[i] = new Anim(0f, 16f);
        }
    }

    @Override
    public boolean shouldPause() {
        return true;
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
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        boolean sp = this.client != null && this.client.isInSingleplayer();

        c.rect(0f, 0f, screenW, screenH, 0f, Colors.alpha(0xFF07110C, 0.52f));

        float enter = Easing.outBack(Math.min(1f, age / 0.28f));
        panelW = 300f;
        panelH = sp ? 304f : 262f;
        panelX = (screenW - panelW) * 0.5f;
        panelY = (screenH - panelH) * 0.5f;

        c.pushAlpha(Math.min(1f, age / 0.18f));
        c.pushScale(panelX + panelW * 0.5f, panelY + panelH * 0.5f, 0.90f + 0.10f * enter);
        PvzTheme.drawPanel(c, panelX, panelY, panelW, panelH, "ПАУЗА", Icons.PAUSE);

        float ix = panelX + 22f;
        float iw = panelW - 44f;
        float y = panelY + 50f;

        hover[0].target(PvzTheme.inside(mx, my, ix, y, iw, 40f) ? 1f : 0f);
        PvzTheme.drawTombstoneButton(c, ix, y, iw, 40f, "Вернуться в игру", null, Icons.PLAY,
                hover[0].update(dt), 0f, true, true, null);
        y += 49f;

        float hw = (iw - 8f) * 0.5f;
        hover[1].target(PvzTheme.inside(mx, my, ix, y, hw, 32f) ? 1f : 0f);
        PvzTheme.drawWoodButton(c, ix, y, hw, 32f, "Достижения", Icons.TROPHY, hover[1].update(dt), 0f, true, 3);
        hover[2].target(PvzTheme.inside(mx, my, ix + hw + 8f, y, hw, 32f) ? 1f : 0f);
        PvzTheme.drawWoodButton(c, ix + hw + 8f, y, hw, 32f, "Статистика", Icons.GAUGE, hover[2].update(dt), 0f, true, 3);
        y += 40f;

        hover[3].target(PvzTheme.inside(mx, my, ix, y, iw, 34f) ? 1f : 0f);
        PvzTheme.drawWoodButton(c, ix, y, iw, 34f, "Настройки", Icons.SETTINGS, hover[3].update(dt), 0f, true, 0);
        y += 42f;

        if (sp) {
            boolean lan = this.client.isIntegratedServerRunning() && this.client.getServer() != null
                    && !this.client.getServer().isRemote();
            hover[4].target(PvzTheme.inside(mx, my, ix, y, iw, 32f) ? 1f : 0f);
            PvzTheme.drawWoodButton(c, ix, y, iw, 32f, "Открыть для сети", Icons.GLOBE, hover[4].update(dt), 0f, lan, 3);
            y += 40f;
        }

        hover[5].target(PvzTheme.inside(mx, my, ix, y, iw, 36f) ? 1f : 0f);
        PvzTheme.drawWoodButton(c, ix, y, iw, 36f, sp ? "Сохранить и выйти" : "Отключиться", Icons.POWER,
                hover[5].update(dt), 0f, true, 2);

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
        boolean sp = this.client.isInSingleplayer();

        float ix = panelX + 22f;
        float iw = panelW - 44f;
        float y = panelY + 50f;
        if (PvzTheme.inside(mx, my, ix, y, iw, 40f)) {
            this.client.setScreen(null);
            this.client.mouse.lockCursor();
            return true;
        }
        y += 49f;
        float hw = (iw - 8f) * 0.5f;
        if (PvzTheme.inside(mx, my, ix, y, hw, 32f) && this.client.player != null) {
            this.client.setScreen(new AdvancementsScreen(this.client.player.networkHandler.getAdvancementHandler(), this));
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + hw + 8f, y, hw, 32f) && this.client.player != null) {
            this.client.setScreen(new StatsScreen(this, this.client.player.getStatHandler()));
            return true;
        }
        y += 40f;
        if (PvzTheme.inside(mx, my, ix, y, iw, 34f)) {
            this.client.setScreen(new OptionsScreen(this, this.client.options));
            return true;
        }
        y += 42f;
        if (sp) {
            if (PvzTheme.inside(mx, my, ix, y, iw, 32f)) {
                this.client.setScreen(new OpenToLanScreen(this));
                return true;
            }
            y += 40f;
        }
        if (PvzTheme.inside(mx, my, ix, y, iw, 36f)) {
            disconnectToMenu();
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    private void disconnectToMenu() {
        if (this.client == null) {
            return;
        }
        boolean sp = this.client.isInSingleplayer();
        this.client.disconnect(Text.literal("Отключение..."));
        if (sp) {
            this.client.setScreen(new PvzTitleScreen());
        } else {
            this.client.setScreen(new PvzMultiplayerScreen(new PvzTitleScreen()));
        }
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (input.key() == GLFW.GLFW_KEY_ESCAPE && this.client != null) {
            this.client.setScreen(null);
            this.client.mouse.lockCursor();
            return true;
        }
        return super.keyPressed(input);
    }
}
