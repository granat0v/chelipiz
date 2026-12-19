package zombie.client.ui.pvz;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import zombie.client.account.AccountManager;
import zombie.client.account.SkinFaces;
import zombie.client.render.AquaRenderer;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.UiLayer;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Custom Plants vs. Zombies themed Account Manager with offline nickname switching, validation, random generator,
 * search filter, skin faces, launcher account restore, and the live dancing PvZ zombie mirroring the active name.
 */
public final class PvzAccountsScreen extends Screen implements UiLayer {
    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("dd.MM HH:mm", Locale.ROOT);

    private final Screen parent;
    private final PvzZombieRenderer zombie = new PvzZombieRenderer();
    private final StringBuilder nameInput = new StringBuilder();
    private final StringBuilder searchInput = new StringBuilder();
    private int focusField = 1; // 0 = none, 1 = add nickname, 2 = search
    private float caretTime;
    private float age;
    private String statusText = "";
    private int statusColor = PvzTheme.LIME_GLOW;
    private float statusTimer;

    private final Anim scrollAnim = new Anim(0f, 14f);
    private float contentHeight;
    private float screenW = 960f;
    private float screenH = 540f;

    // layout cached for click handling
    private float panelX, panelY, panelW, panelH;
    private float listX, listY, listW, listH;
    private final List<AccountManager.Account> shown = new ArrayList<>();

    public PvzAccountsScreen(Screen parent) {
        super(Text.literal("Аккаунты"));
        this.parent = parent;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    private void setStatus(String text, int color) {
        statusText = text;
        statusColor = color;
        statusTimer = 3.2f;
    }

    private void rebuildList() {
        shown.clear();
        String q = searchInput.toString().trim().toLowerCase(Locale.ROOT);
        for (AccountManager.Account a : AccountManager.INSTANCE.accounts()) {
            if (q.isEmpty() || a.name().toLowerCase(Locale.ROOT).contains(q)) {
                shown.add(a);
            }
        }
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        age += dt;
        caretTime += dt;
        if (statusTimer > 0f) {
            statusTimer = Math.max(0f, statusTimer - dt);
        }
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        rebuildList();

        PvzTheme.drawBackdrop(c, screenW, screenH, age, mx, my, 0.34f);

        float enter = Easing.outCubic(Math.min(1f, age / 0.32f));
        panelX = Math.max(22f, screenW * 0.04f);
        panelY = 26f;
        panelW = Math.min(540f, screenW * 0.59f);
        panelH = screenH - 52f;

        c.pushAlpha(enter);
        c.pushTranslate((1f - enter) * -28f, 0f);
        PvzTheme.drawPanel(c, panelX, panelY, panelW, panelH, "АККАУНТЫ", Icons.USER);

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;

        // 1) add / quick-login bar
        float fieldW = iw - 216f;
        boolean invalid = nameInput.length() > 0 && !AccountManager.validName(nameInput.toString());
        PvzTheme.drawTextField(c, ix, y, fieldW, 30f, nameInput.toString(), "Ник (3–16 символов A-Z, 0-9, _)",
                focusField == 1, PvzTheme.inside(mx, my, ix, y, fieldW, 30f) ? 1f : 0f, caretTime, invalid);
        float bx = ix + fieldW + 6f;
        PvzTheme.drawWoodButton(c, bx, y, 76f, 30f, "Добавить", Icons.ADD,
                PvzTheme.inside(mx, my, bx, y, 76f, 30f) ? 1f : 0f, 0f, !invalid && nameInput.length() >= 3, 1);
        bx += 82f;
        PvzTheme.drawWoodButton(c, bx, y, 68f, 30f, "Войти", Icons.PLAY,
                PvzTheme.inside(mx, my, bx, y, 68f, 30f) ? 1f : 0f, 0f, !invalid && nameInput.length() >= 3, 0);
        bx += 74f;
        PvzTheme.drawWoodButton(c, bx, y, 54f, 30f, "", Icons.REFRESH,
                PvzTheme.inside(mx, my, bx, y, 54f, 30f) ? 1f : 0f, 0f, true, 3);
        y += 38f;

        // 2) search + status line
        float sw = iw * 0.56f;
        PvzTheme.drawTextField(c, ix, y, sw, 26f, searchInput.toString(), "Поиск по сохранённым…",
                focusField == 2, PvzTheme.inside(mx, my, ix, y, sw, 26f) ? 1f : 0f, caretTime, false);
        if (statusTimer > 0f) {
            float a = Math.min(1f, statusTimer);
            c.textRight(Fonts.TEXT_BOLD, statusText, ix + iw, y + 13f, 8.8f, Colors.alpha(statusColor, a));
        } else {
            c.textRight(Fonts.TEXT, "Всего: " + AccountManager.INSTANCE.accounts().size(), ix + iw, y + 13f, 8.8f,
                    PvzTheme.MUTED_TEXT);
        }
        y += 34f;

        // 3) launcher original account pinned row
        String origName = AccountManager.INSTANCE.originalName();
        boolean origActive = AccountManager.INSTANCE.originalActive();
        drawAccountRow(c, ix, y, iw, 44f, origName, "Аккаунт лаунчера", origActive, false, mx, my);
        y += 52f;

        // 4) scrollable offline accounts list
        listX = ix;
        listY = y;
        listW = iw;
        listH = Math.max(80f, panelY + panelH - 54f - listY);
        float rowH = 44f;
        float rowGap = 7f;
        contentHeight = Math.max(0f, shown.size() * (rowH + rowGap) - rowGap);
        float maxScroll = Math.max(0f, contentHeight - listH);
        scrollAnim.target(Math.max(0f, Math.min(maxScroll, scrollAnim.target())));
        float sc = scrollAnim.step(dt);

        c.pushClip(listX - 2f, listY, listW + 4f, listH);
        if (shown.isEmpty()) {
            c.textCentered(Fonts.TEXT_BOLD,
                    AccountManager.INSTANCE.accounts().isEmpty()
                            ? "Пока нет оффлайн-аккаунтов. Введите ник или нажмите обновить!"
                            : "Ничего не найдено",
                    listX + listW * 0.5f, listY + Math.min(60f, listH * 0.45f), 9.6f, PvzTheme.MUTED_TEXT);
        } else {
            float ry = listY - sc;
            for (AccountManager.Account a : shown) {
                if (ry + rowH >= listY - 8f && ry <= listY + listH + 8f) {
                    boolean active = AccountManager.INSTANCE.isActive(a.name());
                    String sub = a.lastUsed() > 0L ? "Был: " + DATE_FMT.format(new Date(a.lastUsed())) : "Оффлайн аккаунт";
                    drawAccountRow(c, listX, ry, listW - 10f, rowH, a.name(), sub, active, true, mx, my);
                }
                ry += rowH + rowGap;
            }
        }
        c.popClip();
        PvzTheme.drawScrollbar(c, listX + listW - 5f, listY, listH, sc, contentHeight, listH);

        // 5) bottom bar
        float by = panelY + panelH - 42f;
        PvzTheme.drawWoodButton(c, ix, by, 120f, 30f, "Назад", Icons.PREV,
                PvzTheme.inside(mx, my, ix, by, 120f, 30f) ? 1f : 0f, 0f, true, 3);
        c.textRight(Fonts.TEXT, "Смена ника применится к следующему миру или серверу", ix + iw, by + 15f, 8.2f,
                Colors.alpha(PvzTheme.MUTED_TEXT, 0.85f));

        c.popTransform();
        c.popAlpha();

        // right side: live dancing PvZ zombie synced with the active account!
        float zX = panelX + panelW + (screenW - (panelX + panelW)) * 0.52f;
        float zY = screenH * 0.82f;
        float zScale = Math.max(0.76f, Math.min(1.26f, screenH / 465f));
        if (screenW - (panelX + panelW) > 180f) {
            zombie.render(c, zX, zY, zScale, mx, my, dt);
        }
    }

    private void drawAccountRow(Canvas c, float x, float y, float w, float h, String name, String sub,
                                boolean active, boolean removable, float mx, float my) {
        boolean hov = PvzTheme.inside(mx, my, x, y, w, h);
        Shape card = Shape.rect(x, y, w, h, 9f);
        c.gradientV(card,
                active ? 0xFF2D4B28 : (hov ? 0xFF334239 : 0xFF27312B),
                active ? 0xFF1B3318 : 0xFF1A221D);
        c.stroke(card, active ? 1.8f : 1.3f,
                Colors.alpha(active ? PvzTheme.LIME_GLOW : (hov ? PvzTheme.GRASS_BRIGHT : PvzTheme.OUTLINE),
                        active ? 0.9f : (hov ? 0.55f : 0.8f)));

        float fs = 28f;
        float fx = x + 8f;
        float fy = y + (h - fs) * 0.5f;
        c.rect(fx - 1f, fy - 1f, fs + 2f, fs + 2f, 4f, PvzTheme.OUTLINE);
        if (!SkinFaces.draw(c, name, fx, fy, fs)) {
            c.rect(fx, fy, fs, fs, 3f, PvzTheme.GRASS_MID);
        }

        float tx = fx + fs + 11f;
        c.text(Fonts.DISPLAY, name, tx, y + 15.5f, 11.2f, active ? PvzTheme.LIME_GLOW : PvzTheme.BONE_TEXT);
        c.text(Fonts.TEXT, sub, tx, y + 29.5f, 8.2f, active ? 0xFFC5F5B0 : PvzTheme.MUTED_TEXT);

        float right = x + w - 8f;
        if (removable) {
            float delX = right - 26f;
            float delY = y + (h - 24f) * 0.5f;
            PvzTheme.drawWoodButton(c, delX, delY, 26f, 24f, "", Icons.DELETE,
                    PvzTheme.inside(mx, my, delX, delY, 26f, 24f) ? 1f : 0f, 0f, true, 2);
            right = delX - 6f;
        }
        if (active) {
            PvzTheme.drawBadge(c, right, y + h * 0.5f, "АКТИВЕН", PvzTheme.LIME_GLOW, true);
        } else {
            float useW = 74f;
            float useX = right - useW;
            float useY = y + (h - 24f) * 0.5f;
            PvzTheme.drawWoodButton(c, useX, useY, useW, 24f, "Выбрать", 0,
                    PvzTheme.inside(mx, my, useX, useY, useW, 24f) ? 1f : 0f, 0f, true, 1);
        }
    }

    private void tryAddOrLogin(boolean loginNow) {
        String name = nameInput.toString().trim();
        if (!AccountManager.validName(name)) {
            setStatus("Неверный ник (A-Z, 0-9, _, 3–16)", PvzTheme.DANGER);
            return;
        }
        boolean added = AccountManager.INSTANCE.add(name);
        if (loginNow) {
            AccountManager.INSTANCE.login(name);
            zombie.celebrateAccountSwitch();
            setStatus("Вход выполнен: " + name, PvzTheme.LIME_GLOW);
            nameInput.setLength(0);
        } else if (added) {
            setStatus("Добавлен: " + name, PvzTheme.LIME_GLOW);
            nameInput.setLength(0);
        } else {
            setStatus("Такой ник уже есть", PvzTheme.GOLD);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;
        float fieldW = iw - 216f;

        if (PvzTheme.inside(mx, my, ix, y, fieldW, 30f)) {
            focusField = 1;
            caretTime = 0f;
            return true;
        }
        float bx = ix + fieldW + 6f;
        if (PvzTheme.inside(mx, my, bx, y, 76f, 30f)) {
            tryAddOrLogin(false);
            return true;
        }
        bx += 82f;
        if (PvzTheme.inside(mx, my, bx, y, 68f, 30f)) {
            tryAddOrLogin(true);
            return true;
        }
        bx += 74f;
        if (PvzTheme.inside(mx, my, bx, y, 54f, 30f)) {
            nameInput.setLength(0);
            nameInput.append(AccountManager.INSTANCE.randomName());
            focusField = 1;
            caretTime = 0f;
            return true;
        }
        y += 38f;
        float sw = iw * 0.56f;
        if (PvzTheme.inside(mx, my, ix, y, sw, 26f)) {
            focusField = 2;
            caretTime = 0f;
            return true;
        }
        focusField = 0;
        y += 34f;

        // launcher original account row
        if (PvzTheme.inside(mx, my, ix, y, iw, 44f)) {
            AccountManager.INSTANCE.restoreOriginal();
            zombie.celebrateAccountSwitch();
            setStatus("Возвращён аккаунт лаунчера", PvzTheme.GOLD);
            return true;
        }

        // offline list
        if (PvzTheme.inside(mx, my, listX, listY, listW, listH)) {
            float ry = listY - scrollAnim.value();
            float rowH = 44f, rowGap = 7f;
            for (AccountManager.Account a : shown) {
                float rw = listW - 10f;
                if (PvzTheme.inside(mx, my, listX, ry, rw, rowH)) {
                    float delX = listX + rw - 34f;
                    if (mx >= delX && mx <= delX + 26f) {
                        AccountManager.INSTANCE.remove(a.name());
                        setStatus("Удалён: " + a.name(), PvzTheme.DANGER);
                    } else {
                        AccountManager.INSTANCE.login(a.name());
                        zombie.celebrateAccountSwitch();
                        setStatus("Активен: " + a.name(), PvzTheme.LIME_GLOW);
                    }
                    return true;
                }
                ry += rowH + rowGap;
            }
        }

        // back button
        float by = panelY + panelH - 42f;
        if (PvzTheme.inside(mx, my, ix, by, 120f, 30f)) {
            this.client.setScreen(parent);
            return true;
        }

        if (zombie.onClick(mx, my)) {
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        scrollAnim.target(scrollAnim.target() - (float) verticalAmount * 36f);
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        int cp = input.codepoint();
        if (focusField == 1 && nameInput.length() < 16) {
            if ((cp >= 'A' && cp <= 'Z') || (cp >= 'a' && cp <= 'z') || (cp >= '0' && cp <= '9') || cp == '_') {
                nameInput.append((char) cp);
                caretTime = 0f;
                return true;
            }
        } else if (focusField == 2 && searchInput.length() < 24 && cp >= 32) {
            searchInput.appendCodePoint(cp);
            caretTime = 0f;
            return true;
        }
        return super.charTyped(input);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (key == GLFW.GLFW_KEY_ESCAPE && this.client != null) {
            this.client.setScreen(parent);
            return true;
        }
        if (key == GLFW.GLFW_KEY_BACKSPACE) {
            StringBuilder sb = focusField == 1 ? nameInput : (focusField == 2 ? searchInput : null);
            if (sb != null && sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
                caretTime = 0f;
                return true;
            }
        }
        if ((key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) && focusField == 1) {
            tryAddOrLogin(true);
            return true;
        }
        return super.keyPressed(input);
    }
}
