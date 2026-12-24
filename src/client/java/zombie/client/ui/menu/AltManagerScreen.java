package zombie.client.ui.menu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import zombie.client.account.AccountManager;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Glass;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Standalone Liquid Glass AltManager screen opened from the vanilla main menu ({@code TitleScreen})
 * and server list ({@code MultiplayerScreen}). Shares {@link AccountsView} with ClickGui's Accounts page.
 */
public final class AltManagerScreen extends Screen implements UiLayer {
    private static final float OUTER_PAD = 24f;
    private static final float HEADER_H = 50f;
    private static final float FOOTER_H = 44f;
    private static final float PAD_X = 18f;

    /** Implemented by parent screens that show a live AltManager button needing label refresh on close. */
    public interface Refreshable {
        void zombie$refreshAltButton();
    }

    private final Screen parent;
    private final AccountsView view = new AccountsView(true);
    private final Anim openAnim = new Anim(0f, 12f);
    private final Anim closeHover = new Anim(0f, 16f);
    private final Anim backHover = new Anim(0f, 16f);

    private float screenW = 960f;
    private float screenH = 540f;
    private float panelX, panelY, panelW, panelH;
    private float closeX, closeY;
    private float backX, backY, backW;
    private Cursor cursor = StandardCursors.ARROW;

    public AltManagerScreen(Screen parent) {
        super(Text.literal("AltManager"));
        this.parent = parent;
    }

    // ------------------------------------------------------------------ menu button helpers

    public static ButtonWidget createMenuButton(Screen parent, TextRenderer textRenderer,
                                                int x, int y, int maxWidth, boolean showName) {
        String label = formatButtonLabel(textRenderer, maxWidth, showName);
        int width = computeButtonWidth(textRenderer, label, maxWidth);
        return ButtonWidget.builder(Text.literal(label),
                        btn -> MinecraftClient.getInstance().setScreen(new AltManagerScreen(parent)))
                .dimensions(x, y, width, 20)
                .tooltip(Tooltip.of(formatTooltip()))
                .build();
    }

    public static void refreshMenuButton(ButtonWidget button, TextRenderer textRenderer,
                                         int maxWidth, boolean showName) {
        if (button == null) {
            return;
        }
        String label = formatButtonLabel(textRenderer, maxWidth, showName);
        button.setMessage(Text.literal(label));
        button.setWidth(computeButtonWidth(textRenderer, label, maxWidth));
        button.setTooltip(Tooltip.of(formatTooltip()));
    }

    private static String formatButtonLabel(TextRenderer textRenderer, int maxWidth, boolean showName) {
        if (!showName) {
            return "Аккаунты";
        }
        String name = AccountManager.INSTANCE.currentName();
        if (name == null || name.isEmpty()) {
            return "Аккаунты";
        }
        String prefix = "Аккаунты · ";
        String full = prefix + name;
        int avail = Math.max(48, maxWidth - 16);
        if (textRenderer.getWidth(full) <= avail) {
            return full;
        }
        String trimmed = name;
        while (trimmed.length() > 3 && textRenderer.getWidth(prefix + trimmed + "…") > avail) {
            trimmed = trimmed.substring(0, trimmed.length() - 1);
        }
        if (textRenderer.getWidth(prefix + trimmed + "…") <= avail) {
            return prefix + trimmed + "…";
        }
        return "Аккаунты";
    }

    private static int computeButtonWidth(TextRenderer textRenderer, String label, int maxWidth) {
        int raw = textRenderer.getWidth(label) + 18;
        return Math.max(72, Math.min(maxWidth, raw));
    }

    private static Text formatTooltip() {
        String name = AccountManager.INSTANCE.currentName();
        String mode = AccountManager.INSTANCE.originalActive() ? "лаунчер" : "офлайн";
        return Text.literal("AltManager · " + (name.isEmpty() ? "—" : name) + " (" + mode + ")");
    }

    // ------------------------------------------------------------------ Screen lifecycle

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        view.hidden();
        if (parent instanceof Refreshable r) {
            r.zombie$refreshAltButton();
        }
        if (this.client != null) {
            this.client.setScreen(parent);
        }
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        if (this.client != null && this.client.world == null) {
            this.renderPanoramaBackground(context, deltaTicks);
        }
        context.setCursor(cursor);
    }

    @Override
    public void renderBackdrop(Canvas c, float dt) {
        float w = c.width() / AquaRenderer.uiScale();
        float h = c.height() / AquaRenderer.uiScale();
        float enter = Easing.outCubic(openAnim.get());
        c.fill(Shape.rect(0f, 0f, w, h), Colors.alpha(0xFF060A12, 0.52f * enter));
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        cursor = StandardCursors.ARROW;

        float enter = Easing.outCubic(openAnim.update(dt, 1f));
        panelW = Math.min(620f, Math.max(420f, screenW - OUTER_PAD * 2f));
        panelH = Math.min(468f, Math.max(320f, screenH - OUTER_PAD * 2f));
        panelX = (screenW - panelW) * 0.5f;
        panelY = (screenH - panelH) * 0.5f;

        c.pushAlpha(enter);
        c.pushTranslate(0f, (1f - enter) * 14f);

        Shape panel = Shape.rect(panelX, panelY, panelW, panelH, Theme.RADIUS);
        Glass.pane(c, panel, 24f);

        // Header
        float hcy = panelY + HEADER_H * 0.5f;
        c.circle(panelX + PAD_X + 13f, hcy, 13f, Colors.alpha(Theme.accent, 0.16f));
        c.icon(Icons.KEY, panelX + PAD_X + 13f, hcy, 11.5f, Theme.accent);
        float titleX = panelX + PAD_X + 34f;
        float tw = c.text(Fonts.DISPLAY, "AltManager", titleX, hcy - 5.5f, 15f, Theme.TEXT);
        c.text(Fonts.TEXT, "Офлайн-аккаунты · AccountManager", titleX, hcy + 9f, 8.2f, Theme.TEXT_DIM);

        String countLabel = AccountManager.INSTANCE.accounts().size() + " сохр.";
        float cw = Fonts.TEXT_BOLD.width(countLabel, 7.6f) + 12f;
        float pillX = titleX + tw + 9f;
        c.rect(pillX, hcy - 12.5f, cw, 14f, 7f, Theme.WELL);
        c.textCentered(Fonts.TEXT_BOLD, countLabel, pillX + cw * 0.5f, hcy - 5.5f, 7.6f, Theme.TEXT_DIM);

        // Close icon button
        closeX = panelX + panelW - PAD_X - 24f;
        closeY = hcy - 12f;
        boolean overClose = inside(mx, my, closeX, closeY, 24f, 24f);
        float chv = closeHover.update(dt, overClose ? 1f : 0f);
        c.rect(closeX, closeY, 24f, 24f, 7f, Colors.lerp(Theme.SURFACE, Theme.SURFACE_ACTIVE, chv));
        c.icon(Icons.CLOSE, closeX + 12f, hcy, 10.5f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, chv));
        if (overClose) {
            cursor = StandardCursors.POINTING_HAND;
        }

        // Divider under header
        c.rect(panelX + PAD_X, panelY + HEADER_H, panelW - PAD_X * 2f, 1f, 0f, Theme.HAIRLINE);

        // Body (shared AccountsView in modal scroll mode)
        float bodyX = panelX + PAD_X;
        float bodyY = panelY + HEADER_H + 10f;
        float bodyW = panelW - PAD_X * 2f;
        float bodyH = panelY + panelH - FOOTER_H - bodyY - 6f;
        view.render(c, bodyX, bodyY, bodyW, bodyH, mx, my, dt);
        if (view.overTextField(mx, my)) {
            cursor = StandardCursors.IBEAM;
        } else if (view.wantsPointer(mx, my)) {
            cursor = StandardCursors.POINTING_HAND;
        }

        // Footer
        float fy = panelY + panelH - FOOTER_H;
        c.rect(panelX + PAD_X, fy, panelW - PAD_X * 2f, 1f, 0f, Theme.HAIRLINE);
        String backLabel = "Назад";
        backW = Fonts.TEXT_BOLD.width(backLabel, 9f) + 34f;
        backX = panelX + PAD_X;
        backY = fy + (FOOTER_H - 26f) * 0.5f;
        boolean overBack = inside(mx, my, backX, backY, backW, 26f);
        float bhv = backHover.update(dt, overBack ? 1f : 0f);
        c.rect(backX, backY, backW, 26f, 8f, Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, bhv));
        c.icon(Icons.PREV, backX + 13f, backY + 13f, 9.5f, Theme.TEXT_DIM);
        c.text(Fonts.TEXT_BOLD, backLabel, backX + 23f, backY + 13f, 9f, Theme.TEXT);
        if (overBack) {
            cursor = StandardCursors.POINTING_HAND;
        }

        c.textRight(Fonts.TEXT, "Смена действует для следующего мира или сервера · Esc — закрыть",
                panelX + panelW - PAD_X, fy + FOOTER_H * 0.5f, 8f, Theme.TEXT_FAINT);

        c.popTransform();
        c.popAlpha();
    }

    // ------------------------------------------------------------------ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0) {
            return false;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        if (inside(mx, my, closeX, closeY, 24f, 24f) || inside(mx, my, backX, backY, backW, 26f)) {
            close();
            return true;
        }
        if (view.mouseClicked(mx, my, click.button())) {
            return true;
        }
        if (!inside(mx, my, panelX, panelY, panelW, panelH)) {
            close();
            return true;
        }
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        float mx = AquaRenderer.fromGuiScaled(mouseX);
        float my = AquaRenderer.fromGuiScaled(mouseY);
        return view.mouseScrolled(mx, my, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        if (view.keyPressed(key, input.hasCtrl())) {
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!input.isValidChar()) {
            return false;
        }
        if (view.charTyped(input.asString())) {
            return true;
        }
        return super.charTyped(input);
    }

    private static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }
}
