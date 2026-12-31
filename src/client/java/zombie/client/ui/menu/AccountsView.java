package zombie.client.ui.menu;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import org.lwjgl.glfw.GLFW;
import zombie.client.account.AccountManager;
import zombie.client.account.SkinFaces;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Shared AltManager UI panel backed by {@link AccountManager} and {@link SkinFaces}.
 * Used as a standalone modal ({@link AltManagerScreen}) from the main/multiplayer menus.
 */
public final class AccountsView {
    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("dd.MM HH:mm", Locale.ROOT);

    private static final float GAP = 8f;
    private static final float HERO_H = 58f;
    private static final float BAR_H = 40f;
    private static final float SEARCH_H = 28f;
    private static final float ROW_H = 44f;
    private static final float ROW_GAP = 6f;
    private static final float BTN_H = 24f;
    private static final float ICON_BTN = 24f;
    private static final float CONFIRM_TIME = 2.6f;

    private static final float NAME_SIZE = 10.5f;
    private static final float LABEL_SIZE = 9f;
    private static final float DESC_SIZE = 8f;
    private static final float SMALL_SIZE = 8.2f;

    private final boolean modalMode;
    private final StringBuilder nameInput = new StringBuilder();
    private final StringBuilder searchInput = new StringBuilder();
    /** 0 = none, 1 = add nickname, 2 = search. */
    private int focusField;
    private float caretTime;

    private String status = "";
    private int statusColor = 0;
    private float statusAge = 10f;

    private String confirmDelete;
    private float confirmAge;

    private final Anim scrollAnim = new Anim(0f, 15f);
    private float listX, listY, listW, listH;
    private float listContentH;

    private final Anim fieldHover = new Anim(0f, 16f);
    private final Anim searchHover = new Anim(0f, 16f);
    private final Anim addHover = new Anim(0f, 16f);
    private final Anim loginHover = new Anim(0f, 16f);
    private final Anim randHover = new Anim(0f, 16f);
    private final Anim restoreHeroHover = new Anim(0f, 16f);
    private final Anim copyHeroHover = new Anim(0f, 16f);
    private final Anim clearSearchHover = new Anim(0f, 16f);
    private final Map<String, RowAnims> rowAnims = new HashMap<>();

    private final List<Hit> hits = new ArrayList<>();
    private final List<Hit> listHits = new ArrayList<>();
    private final List<Rect> textRects = new ArrayList<>();
    private final List<AccountManager.Account> shown = new ArrayList<>();

    private record Hit(float x, float y, float w, float h, int nextFocus, Runnable action) {
    }

    private record Rect(float x, float y, float w, float h) {
    }

    private static final class RowAnims {
        final Anim hover = new Anim(0f, 16f);
        final Anim login = new Anim(0f, 16f);
        final Anim copy = new Anim(0f, 16f);
        final Anim delete = new Anim(0f, 16f);
    }

    public AccountsView(boolean modalMode) {
        this.modalMode = modalMode;
        this.focusField = modalMode ? 1 : 0;
    }

    /**
     * Renders the view into the box starting at (x, y) with width {@code w}.
     * In modal mode, {@code maxHeight} bounds the overall view so only the account list scrolls.
     * In page mode, all rows render sequentially and the full height is returned.
     */
    public float render(Canvas c, float x, float y, float w, float maxHeight, float mx, float my, float dt) {
        hits.clear();
        listHits.clear();
        textRects.clear();
        caretTime += dt;
        statusAge += dt;
        if (confirmDelete != null) {
            confirmAge += dt;
            if (confirmAge > CONFIRM_TIME) {
                confirmDelete = null;
            }
        }

        rebuildShown();
        float curY = y;

        // 1) Active account hero banner
        drawHero(c, x, curY, w, mx, my, dt);
        curY += HERO_H + GAP;

        // 2) Add / quick-login bar
        drawAddBar(c, x, curY, w, mx, my, dt);
        curY += BAR_H + GAP;

        // 3) Search field + animated status line
        drawSearchRow(c, x, curY, w, mx, my, dt);
        curY += SEARCH_H + GAP;

        // 4) Pinned launcher account row (shown if query matches or query is empty)
        String origName = AccountManager.INSTANCE.originalName();
        String query = searchInput.toString().trim().toLowerCase(Locale.ROOT);
        boolean showLauncher = query.isEmpty() || origName.toLowerCase(Locale.ROOT).contains(query);
        if (showLauncher) {
            drawAccountRow(c, x, curY, w, origName, "Исходный аккаунт лаунчера",
                    AccountManager.INSTANCE.originalActive(), false, true, mx, my, dt, false);
            curY += ROW_H + GAP;
            // Subtle hairline divider between launcher account and saved offline list
            c.rect(x + 8f, curY - GAP * 0.5f - 0.5f, w - 16f, 1f, 0f, Theme.HAIRLINE);
        }

        // 5) Saved offline accounts list
        listX = x;
        listY = curY;
        listW = w;
        listContentH = shown.isEmpty() ? 76f : shown.size() * (ROW_H + ROW_GAP) - ROW_GAP;

        if (modalMode) {
            listH = Math.max(88f, y + maxHeight - curY - 4f);
            float maxScroll = Math.max(0f, listContentH - listH);
            scrollAnim.target(Math.max(0f, Math.min(maxScroll, scrollAnim.target())));
            float sc = scrollAnim.update(dt);
            boolean inList = inside(mx, my, listX, listY, listW, listH);
            float lmx = inList ? mx : -1.0e4f;
            float lmy = inList ? my : -1.0e4f;
            float rw = maxScroll > 0.5f ? listW - 8f : listW;

            c.pushClip(listX - 2f, listY, listW + 4f, listH);
            if (shown.isEmpty()) {
                drawEmptyLine(c, listX, listY, listW);
            } else {
                float ry = listY - sc;
                for (AccountManager.Account a : shown) {
                    if (ry + ROW_H >= listY - 8f && ry <= listY + listH + 8f) {
                        String sub = formatSub(a);
                        drawAccountRow(c, listX, ry, rw, a.name(), sub,
                                AccountManager.INSTANCE.isActive(a.name()), true, false, lmx, lmy, dt, true);
                    }
                    ry += ROW_H + ROW_GAP;
                }
            }
            c.popClip();

            if (maxScroll > 0.5f) {
                float barH = Math.max(24f, listH * (listH / listContentH));
                float barY = listY + (listH - barH) * (sc / maxScroll);
                c.rect(listX + listW - 3f, listY, 2f, listH, 1f, Colors.alpha(Theme.HAIRLINE, 0.45f));
                c.rect(listX + listW - 3f, barY, 2f, barH, 1f, Colors.alpha(Theme.TEXT_FAINT, inList ? 0.9f : 0.5f));
            }
            return maxHeight;
        } else {
            listH = listContentH;
            if (shown.isEmpty()) {
                drawEmpty(c, x, curY, w, 76f);
                curY += 76f;
            } else {
                float ry = curY;
                for (AccountManager.Account a : shown) {
                    String sub = formatSub(a);
                    drawAccountRow(c, x, ry, w, a.name(), sub,
                            AccountManager.INSTANCE.isActive(a.name()), true, false, mx, my, dt, false);
                    ry += ROW_H + ROW_GAP;
                }
                curY = ry - ROW_GAP;
            }
            curY += 10f;
            c.textCentered(Fonts.TEXT, "Смена аккаунта применяется при следующем входе в мир или на сервер",
                    x + w * 0.5f, curY + 5f, SMALL_SIZE, Theme.TEXT_FAINT);
            return curY + 14f - y;
        }
    }

    private void drawHero(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        Shape card = Shape.rect(x, y, w, HERO_H, Theme.CARD_RADIUS);
        c.fill(card, Colors.alpha(Theme.SURFACE, Theme.DARK ? 0.85f : 0.92f));
        c.gradientH(card, Colors.alpha(Theme.accent, 0.09f), 0x00000000);
        c.stroke(card, 0.9f, Colors.alpha(Theme.accent, 0.24f));

        String current = AccountManager.INSTANCE.currentName();
        boolean offline = !AccountManager.INSTANCE.originalActive();
        float fs = 36f;
        float fx = x + 11f;
        float fy = y + (HERO_H - fs) * 0.5f;
        drawFaceFrame(c, current, fx, fy, fs, true);

        // Right-side buttons
        float right = x + w - 12f;
        float cy = y + HERO_H * 0.5f;
        if (offline) {
            String back = "Вернуть лаунчер";
            float bw = buttonWidth(back);
            float bx = right - bw;
            float by = cy - 13f;
            float hv = restoreHeroHover.update(dt, inside(mx, my, bx, by, bw, 26f) ? 1f : 0f);
            drawButton(c, back, bx, by, bw, 26f, false, hv);
            hits.add(new Hit(bx, by, bw, 26f, 0, () -> {
                AccountManager.INSTANCE.restoreOriginal();
                say("Возвращён аккаунт лаунчера", Theme.accent);
            }));
            right = bx - 6f;
        }
        float cbx = right - 26f;
        float cby = cy - 13f;
        float chv = copyHeroHover.update(dt, inside(mx, my, cbx, cby, 26f, 26f) ? 1f : 0f);
        c.rect(cbx, cby, 26f, 26f, 7f, Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, chv));
        c.icon(Icons.COPY, cbx + 13f, cy, 11f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, chv));
        hits.add(new Hit(cbx, cby, 26f, 26f, 0, () -> copyName(current)));
        right = cbx - 10f;

        // Text column
        float tx = fx + fs + 13f;
        float maxTextW = Math.max(40f, right - tx);
        String badge = offline ? "ОФЛАЙН" : "ЛАУНЧЕР";
        int badgeColor = Theme.accent;
        float badgeW = Fonts.TEXT_BOLD.width(badge, 7.2f) + 12f;
        String shownName = Fonts.DISPLAY.trim(current.isEmpty() ? "—" : current, 14.5f, Math.max(24f, maxTextW - badgeW - 8f));
        float nw = c.text(Fonts.DISPLAY, shownName, tx, cy - 8f, 14.5f, Theme.TEXT);
        drawBadge(c, tx + nw + 8f, cy - 8f, badge, badgeColor);

        String uuidText = "UUID: " + shortUuid();
        String sub = offline
                ? uuidText + " · активен сохранённый профиль"
                : uuidText + " · исходная сессия";
        c.text(Fonts.TEXT, Fonts.TEXT.trim(sub, DESC_SIZE, maxTextW), tx, cy + 10f, DESC_SIZE, Theme.TEXT_DIM);
    }

    private void drawAddBar(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        c.rect(x, y, w, BAR_H, Theme.CARD_RADIUS, Theme.SURFACE);
        float cy = y + BAR_H * 0.5f;
        float innerH = BAR_H - 12f;
        float innerY = y + 6f;

        String addLabel = "Добавить";
        String loginLabel = "Войти";
        float randW = 28f;
        float loginW = buttonWidth(loginLabel);
        float addW = buttonWidth(addLabel);

        float randX = x + w - 8f - randW;
        float loginX = randX - 6f - loginW;
        float addX = loginX - 6f - addW;
        float fx = x + 8f;
        float fw = Math.max(80f, addX - 8f - fx);

        String input = nameInput.toString();
        boolean invalid = !input.isEmpty() && !AccountManager.validName(input);
        boolean focused = focusField == 1;
        boolean overField = inside(mx, my, fx, innerY, fw, innerH);
        float fh = fieldHover.update(dt, overField || focused ? 1f : 0f);
        Shape field = Shape.rect(fx, innerY, fw, innerH, 8f);
        c.fill(field, Colors.lerp(Theme.WELL, Theme.SURFACE_HOVER, fh * 0.45f));
        if (invalid) {
            c.stroke(field, 1f, Colors.alpha(Theme.WARN, 0.85f));
        } else if (focused) {
            c.stroke(field, 1f, Colors.alpha(Theme.accent, 0.65f));
        }
        c.icon(Icons.USER, fx + 13f, cy, 10f, invalid ? Theme.WARN : (focused ? Theme.accent : Theme.TEXT_FAINT));

        float tx = fx + 25f;
        float clipW = Math.max(10f, fw - 32f);
        c.pushClip(tx, innerY, clipW, innerH);
        if (input.isEmpty()) {
            c.text(Fonts.TEXT, Fonts.TEXT.trim("Ник (A–Z, 0–9, _, 3–16)", LABEL_SIZE, clipW), tx, cy, LABEL_SIZE, Theme.TEXT_FAINT);
        }
        float adv = c.text(Fonts.TEXT, input, tx, cy, LABEL_SIZE, invalid ? Theme.WARN : Theme.TEXT);
        if (focused && (caretTime % 1f) < 0.55f) {
            c.rect(tx + adv + 1f, cy - 5.5f, 1f, 11f, 0.5f, invalid ? Theme.WARN : Theme.accent);
        }
        c.popClip();
        textRects.add(new Rect(fx, innerY, fw, innerH));
        hits.add(new Hit(fx, innerY, fw, innerH, 1, () -> caretTime = 0f));

        boolean canSubmit = AccountManager.validName(input);
        float ah = addHover.update(dt, canSubmit && inside(mx, my, addX, innerY, addW, innerH) ? 1f : 0f);
        c.pushAlpha(canSubmit ? 1f : 0.48f);
        drawButton(c, addLabel, addX, innerY, addW, innerH, false, ah);
        c.popAlpha();
        hits.add(new Hit(addX, innerY, addW, innerH, 1, () -> tryAddOrLogin(false)));

        float lh = loginHover.update(dt, canSubmit && inside(mx, my, loginX, innerY, loginW, innerH) ? 1f : 0f);
        c.pushAlpha(canSubmit ? 1f : 0.55f);
        drawButton(c, loginLabel, loginX, innerY, loginW, innerH, true, lh);
        c.popAlpha();
        hits.add(new Hit(loginX, innerY, loginW, innerH, 1, () -> tryAddOrLogin(true)));

        float rh = randHover.update(dt, inside(mx, my, randX, innerY, randW, innerH) ? 1f : 0f);
        c.rect(randX, innerY, randW, innerH, 8f, Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, rh));
        c.icon(Icons.REFRESH, randX + randW * 0.5f, cy, 11.5f, Colors.lerp(Theme.TEXT_DIM, Theme.accent, rh));
        hits.add(new Hit(randX, innerY, randW, innerH, 1, () -> {
            nameInput.setLength(0);
            nameInput.append(AccountManager.INSTANCE.randomName());
            caretTime = 0f;
            say("Сгенерирован ник: " + nameInput, Theme.TEXT_DIM);
        }));
    }

    private void drawSearchRow(Canvas c, float x, float y, float w, float mx, float my, float dt) {
        float sw = Math.min(250f, w * 0.48f);
        float cy = y + SEARCH_H * 0.5f;
        boolean focused = focusField == 2;
        boolean over = inside(mx, my, x, y, sw, SEARCH_H);
        float sh = searchHover.update(dt, over || focused ? 1f : 0f);
        Shape field = Shape.rect(x, y, sw, SEARCH_H, 8f);
        c.fill(field, Colors.lerp(Theme.WELL, Theme.SURFACE, sh * 0.55f));
        if (focused) {
            c.stroke(field, 1f, Colors.alpha(Theme.accent, 0.55f));
        }
        c.icon(Icons.SEARCH, x + 13f, cy, 10f, focused ? Theme.accent : Theme.TEXT_FAINT);
        String q = searchInput.toString();
        float tx = x + 25f;
        float clipW = Math.max(10f, sw - (q.isEmpty() ? 32f : 48f));
        c.pushClip(tx, y, clipW, SEARCH_H);
        if (q.isEmpty()) {
            c.text(Fonts.TEXT, "Поиск по списку…", tx, cy, SMALL_SIZE, Theme.TEXT_FAINT);
        }
        float adv = c.text(Fonts.TEXT, q, tx, cy, SMALL_SIZE, Theme.TEXT);
        if (focused && (caretTime % 1f) < 0.55f) {
            c.rect(tx + adv + 1f, cy - 5f, 1f, 10f, 0.5f, Theme.accent);
        }
        c.popClip();
        textRects.add(new Rect(x, y, sw - (q.isEmpty() ? 0f : 22f), SEARCH_H));
        hits.add(new Hit(x, y, sw - (q.isEmpty() ? 0f : 22f), SEARCH_H, 2, () -> caretTime = 0f));

        if (!q.isEmpty()) {
            float clX = x + sw - 22f;
            float clH = clearSearchHover.update(dt, inside(mx, my, clX, y, 22f, SEARCH_H) ? 1f : 0f);
            c.icon(Icons.CLOSE, clX + 11f, cy, 9.5f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, clH));
            hits.add(new Hit(clX, y, 22f, SEARCH_H, 2, () -> {
                searchInput.setLength(0);
                scrollAnim.target(0f);
            }));
        }

        // Status toast on the right (or account counter when idle)
        float statusSpace = Math.max(20f, w - sw - 12f);
        float sa = statusAge < 3.0f ? Easing.clamp01((3.0f - statusAge) * 2.5f) * Easing.clamp01(statusAge * 8f) : 0f;
        if (sa > 0.02f && !status.isEmpty()) {
            c.pushAlpha(sa);
            c.textRight(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(status, SMALL_SIZE, statusSpace),
                    x + w - 2f, cy, SMALL_SIZE, statusColor == 0 ? Theme.TEXT_DIM : statusColor);
            c.popAlpha();
        } else {
            int total = AccountManager.INSTANCE.accounts().size();
            String count = q.isEmpty()
                    ? "Сохранено: " + total
                    : "Найдено: " + shown.size() + " из " + total;
            c.textRight(Fonts.TEXT, count, x + w - 2f, cy, SMALL_SIZE, Theme.TEXT_FAINT);
        }
    }

    private void drawAccountRow(Canvas c, float x, float y, float w, String name, String sub,
                                boolean active, boolean removable, boolean launcherRow,
                                float mx, float my, float dt, boolean insideScrollList) {
        List<Hit> targetHits = insideScrollList ? listHits : hits;
        RowAnims anims = rowAnims.computeIfAbsent((launcherRow ? "__orig:" : "") + name.toLowerCase(Locale.ROOT), k -> new RowAnims());
        boolean over = inside(mx, my, x, y, w, ROW_H);
        float hv = anims.hover.update(dt, over ? 1f : 0f);
        Shape card = Shape.rect(x, y, w, ROW_H, Theme.CARD_RADIUS);
        int bg = active
                ? Colors.lerp(Colors.alpha(Theme.accent, Theme.DARK ? 0.14f : 0.16f),
                Colors.alpha(Theme.accent, Theme.DARK ? 0.19f : 0.22f), hv)
                : Colors.lerp(Theme.SURFACE, Theme.SURFACE_HOVER, hv);
        c.fill(card, bg);
        if (active) {
            c.stroke(card, 1f, Colors.alpha(Theme.accent, 0.52f));
        } else if (hv > 0.01f) {
            c.stroke(card, 0.8f, Colors.alpha(Theme.HAIRLINE, hv * 0.9f));
        }

        float fs = 28f;
        float fx = x + 9f;
        float fy = y + (ROW_H - fs) * 0.5f;
        drawFaceFrame(c, name, fx, fy, fs, active);

        float cy = y + ROW_H * 0.5f;
        float right = x + w - 9f;
        boolean confirming = removable && name.equals(confirmDelete);

        if (removable) {
            float delX = right - ICON_BTN;
            float delY = cy - ICON_BTN * 0.5f;
            float dh = anims.delete.update(dt, inside(mx, my, delX, delY, ICON_BTN, ICON_BTN) ? 1f : 0f);
            if (confirming || dh > 0.01f) {
                c.rect(delX, delY, ICON_BTN, ICON_BTN, 7f,
                        confirming ? Colors.alpha(Theme.WARN, 0.24f) : Colors.alpha(Theme.SURFACE_ACTIVE, dh));
            }
            c.icon(Icons.DELETE, delX + ICON_BTN * 0.5f, cy, 10.8f,
                    confirming ? Theme.WARN : Colors.lerp(Theme.TEXT_FAINT, Theme.WARN, dh));
            targetHits.add(new Hit(delX, delY, ICON_BTN, ICON_BTN, 0, () -> onDeleteClick(name)));
            right = delX - 4f;

            float cpX = right - ICON_BTN;
            float cpY = cy - ICON_BTN * 0.5f;
            float ch = anims.copy.update(dt, inside(mx, my, cpX, cpY, ICON_BTN, ICON_BTN) ? 1f : 0f);
            if (ch > 0.01f) {
                c.rect(cpX, cpY, ICON_BTN, ICON_BTN, 7f, Colors.alpha(Theme.SURFACE_ACTIVE, ch));
            }
            c.icon(Icons.COPY, cpX + ICON_BTN * 0.5f, cy, 10.5f, Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT, ch));
            targetHits.add(new Hit(cpX, cpY, ICON_BTN, ICON_BTN, 0, () -> copyName(name)));
            right = cpX - 8f;
        }

        if (active) {
            float bw = drawBadgeRight(c, right, cy, "АКТИВЕН", Theme.accent);
            right -= bw + 10f;
        } else {
            String actionLabel = launcherRow ? "Вернуть" : "Войти";
            float bw = Math.max(60f, buttonWidth(actionLabel) - 4f);
            float bx = right - bw;
            float by = cy - BTN_H * 0.5f;
            float bh = anims.login.update(dt, inside(mx, my, bx, by, bw, BTN_H) ? 1f : 0f);
            drawButton(c, actionLabel, bx, by, bw, BTN_H, !launcherRow, bh);
            targetHits.add(new Hit(bx, by, bw, BTN_H, 0, () -> {
                if (launcherRow) {
                    AccountManager.INSTANCE.restoreOriginal();
                    say("Возвращён аккаунт лаунчера", 0xFF34D399);
                } else {
                    AccountManager.INSTANCE.login(name);
                    say("Активен: " + name, Theme.accent);
                }
            }));
            right = bx - 10f;
        }

        // Clicking anywhere on the left area of an inactive row also logs in
        float tx = fx + fs + 11f;
        float textW = Math.max(30f, right - tx);
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, NAME_SIZE, textW), tx, cy - 6.5f, NAME_SIZE,
                active ? Theme.accent : Theme.TEXT);
        String line = confirming ? "Нажмите корзину ещё раз для удаления" : sub;
        int subColor = confirming ? Theme.WARN : (active ? Theme.TEXT_DIM : Theme.TEXT_FAINT);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(line, DESC_SIZE, textW), tx, cy + 7.5f, DESC_SIZE, subColor);

        if (!active) {
            targetHits.add(new Hit(x, y, Math.max(20f, right - x), ROW_H, 0, () -> {
                if (launcherRow) {
                    AccountManager.INSTANCE.restoreOriginal();
                    say("Возвращён аккаунт лаунчера", 0xFF34D399);
                } else {
                    AccountManager.INSTANCE.login(name);
                    say("Активен: " + name, Theme.accent);
                }
            }));
        }
    }

    /** The empty list of the modal: the pinned launcher row is right above it, so a single line. */
    private void drawEmptyLine(Canvas c, float x, float y, float w) {
        boolean noneSaved = AccountManager.INSTANCE.accounts().isEmpty();
        c.textCentered(Fonts.TEXT,
                noneSaved ? "Сохранённых аккаунтов пока нет" : "По запросу ничего не найдено",
                x + w * 0.5f, y + 20f, DESC_SIZE, Theme.TEXT_FAINT);
    }

    private void drawEmpty(Canvas c, float x, float y, float w, float h) {
        float cy = y + h * 0.5f;
        c.icon(Icons.USER, x + w * 0.5f, cy - 14f, 18f, Theme.TEXT_FAINT);
        boolean noneSaved = AccountManager.INSTANCE.accounts().isEmpty();
        c.textCentered(Fonts.TEXT_BOLD,
                noneSaved ? "Сохранённых аккаунтов пока нет" : "По запросу ничего не найдено",
                x + w * 0.5f, cy + 6f, NAME_SIZE, Theme.TEXT_DIM);
        c.textCentered(Fonts.TEXT,
                noneSaved ? "Введите ник сверху и нажмите «Добавить» или «Войти»" : "Попробуйте очистить поиск",
                x + w * 0.5f, cy + 20f, DESC_SIZE, Theme.TEXT_FAINT);
    }

    private void drawFaceFrame(Canvas c, String name, float x, float y, float size, boolean active) {
        Shape frame = Shape.rect(x - 1.5f, y - 1.5f, size + 3f, size + 3f, 4f);
        c.fill(frame, Theme.WELL);
        if (!SkinFaces.draw(c, name, x, y, size)) {
            c.rect(x, y, size, size, 3f, Theme.SURFACE_HOVER);
            c.icon(Icons.USER, x + size * 0.5f, y + size * 0.5f, size * 0.5f, Theme.TEXT_FAINT);
        }
        c.stroke(frame, active ? 1.2f : 0.8f, active ? Colors.alpha(Theme.accent, 0.85f) : Theme.HAIRLINE);
    }

    private void drawBadge(Canvas c, float x, float cy, String label, int color) {
        float w = Fonts.TEXT_BOLD.width(label, 7.2f) + 12f;
        float h = 15f;
        Shape pill = Shape.rect(x, cy - h * 0.5f, w, h, h * 0.5f);
        c.fill(pill, Colors.alpha(color, 0.16f));
        c.stroke(pill, 0.8f, Colors.alpha(color, 0.45f));
        c.textCentered(Fonts.TEXT_BOLD, label, x + w * 0.5f, cy, 7.2f, color);
    }

    private float drawBadgeRight(Canvas c, float right, float cy, String label, int color) {
        float w = Fonts.TEXT_BOLD.width(label, 7.2f) + 14f;
        drawBadge(c, right - w, cy, label, color);
        return w;
    }

    private void drawButton(Canvas c, String label, float x, float y, float w, float h, boolean primary, float hover) {
        int fill = primary ? Colors.lerp(Theme.accent, Theme.TEXT, hover * 0.14f)
                : Colors.lerp(Theme.SURFACE_HOVER, Theme.SURFACE_ACTIVE, hover);
        c.rect(x, y, w, h, Math.min(8f, h * 0.5f), fill);
        c.textCentered(Fonts.TEXT_BOLD, label, x + w * 0.5f, y + h * 0.5f, LABEL_SIZE,
                primary ? Theme.ON_ACCENT : Theme.TEXT);
    }

    private static float buttonWidth(String label) {
        return Fonts.TEXT_BOLD.width(label, LABEL_SIZE) + 22f;
    }

    // ------------------------------------------------------------------ actions

    private void rebuildShown() {
        shown.clear();
        String q = searchInput.toString().trim().toLowerCase(Locale.ROOT);
        for (AccountManager.Account a : AccountManager.INSTANCE.accounts()) {
            if (q.isEmpty() || a.name().toLowerCase(Locale.ROOT).contains(q)) {
                shown.add(a);
            }
        }
    }

    private String formatSub(AccountManager.Account a) {
        if (a.lastUsed() > 0L) {
            return "Был: " + DATE_FMT.format(new Date(a.lastUsed()));
        }
        return "Оффлайн-аккаунт";
    }

    private String shortUuid() {
        MinecraftClient mc = MinecraftClient.getInstance();
        Session s = mc == null ? null : mc.getSession();
        UUID uuid = s == null ? null : s.getUuidOrNull();
        if (uuid == null) {
            return "—";
        }
        String raw = uuid.toString();
        return raw.substring(0, 8) + "…" + raw.substring(raw.length() - 4);
    }

    private void say(String text, int color) {
        status = text;
        statusColor = color;
        statusAge = 0f;
    }

    private void copyName(String name) {
        if (name == null || name.isEmpty()) {
            return;
        }
        MinecraftClient.getInstance().keyboard.setClipboard(name);
        say("Скопировано: " + name, Theme.accent);
    }

    private void onDeleteClick(String name) {
        if (name.equals(confirmDelete)) {
            AccountManager.INSTANCE.remove(name);
            rowAnims.remove(name.toLowerCase(Locale.ROOT));
            confirmDelete = null;
            say("Удалён: " + name, Theme.WARN);
        } else {
            confirmDelete = name;
            confirmAge = 0f;
            say("Нажмите ещё раз, чтобы удалить " + name, Theme.WARN);
        }
    }

    private void tryAddOrLogin(boolean loginNow) {
        String name = nameInput.toString().trim();
        if (!AccountManager.validName(name)) {
            say("Неверный ник: A–Z, 0–9, _, от 3 до 16 символов", Theme.WARN);
            return;
        }
        boolean added = AccountManager.INSTANCE.add(name);
        if (loginNow) {
            AccountManager.INSTANCE.login(name);
            nameInput.setLength(0);
            say("Вход выполнен: " + name, Theme.accent);
        } else if (added) {
            nameInput.setLength(0);
            say("Добавлен: " + name, Theme.accent);
        } else {
            say("Ник «" + name + "» уже есть в списке", Theme.WARN);
        }
    }

    // ------------------------------------------------------------------ input

    public boolean mouseClicked(float mx, float my, int button) {
        if (button != 0) {
            return false;
        }
        if (modalMode && inside(mx, my, listX, listY, listW, listH)) {
            for (Hit h : listHits) {
                if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                    focusField = h.nextFocus;
                    h.action.run();
                    return true;
                }
            }
            focusField = 0;
            return true;
        }
        for (Hit h : hits) {
            if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                focusField = h.nextFocus;
                h.action.run();
                return true;
            }
        }
        focusField = 0;
        return false;
    }

    public boolean mouseScrolled(float mx, float my, double verticalAmount) {
        if (!modalMode || !inside(mx, my, listX, listY, listW, listH)) {
            return false;
        }
        scrollAnim.target(scrollAnim.target() - (float) verticalAmount * 38f);
        return true;
    }

    public boolean keyPressed(int key, boolean ctrl) {
        if (key == GLFW.GLFW_KEY_TAB) {
            focusField = focusField == 1 ? 2 : 1;
            caretTime = 0f;
            return true;
        }
        if (focusField == 0) {
            return false;
        }
        caretTime = 0f;
        StringBuilder sb = focusField == 1 ? nameInput : searchInput;
        switch (key) {
            case GLFW.GLFW_KEY_ESCAPE -> {
                if (modalMode) {
                    return false;
                }
                focusField = 0;
                return true;
            }
            case GLFW.GLFW_KEY_ENTER, GLFW.GLFW_KEY_KP_ENTER -> {
                if (focusField == 1) {
                    tryAddOrLogin(true);
                } else {
                    focusField = 0;
                }
                return true;
            }
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if (ctrl) {
                    sb.setLength(0);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.offsetByCodePoints(sb.length(), -1));
                }
                if (focusField == 2) {
                    scrollAnim.target(0f);
                }
                return true;
            }
            case GLFW.GLFW_KEY_V -> {
                if (ctrl) {
                    paste(MinecraftClient.getInstance().keyboard.getClipboard());
                    return true;
                }
            }
            default -> {
            }
        }
        return true;
    }

    public boolean charTyped(String text) {
        if (focusField == 0 || text == null || text.isEmpty()) {
            return false;
        }
        if (focusField == 1) {
            appendNickChars(text);
        } else {
            appendSearchChars(text);
        }
        caretTime = 0f;
        return true;
    }

    private void paste(String clip) {
        if (clip == null || clip.isEmpty()) {
            return;
        }
        if (focusField == 1) {
            appendNickChars(clip);
        } else if (focusField == 2) {
            appendSearchChars(clip);
        }
    }

    private void appendNickChars(String src) {
        for (int i = 0; i < src.length() && nameInput.length() < 16; i++) {
            char ch = src.charAt(i);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9') || ch == '_') {
                nameInput.append(ch);
            }
        }
    }

    private void appendSearchChars(String src) {
        for (int i = 0; i < src.length() && searchInput.length() < 24; ) {
            int cp = src.codePointAt(i);
            if (cp >= 32) {
                searchInput.appendCodePoint(cp);
            }
            i += Character.charCount(cp);
        }
        scrollAnim.target(0f);
    }

    public boolean capturesKeys() {
        return focusField != 0;
    }

    public boolean overTextField(float mx, float my) {
        for (Rect r : textRects) {
            if (inside(mx, my, r.x, r.y, r.w, r.h)) {
                return true;
            }
        }
        return false;
    }

    public boolean wantsPointer(float mx, float my) {
        if (modalMode && inside(mx, my, listX, listY, listW, listH)) {
            for (Hit h : listHits) {
                if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                    return true;
                }
            }
        }
        for (Hit h : hits) {
            if (inside(mx, my, h.x, h.y, h.w, h.h)) {
                return true;
            }
        }
        return false;
    }

    public void hidden() {
        focusField = 0;
        confirmDelete = null;
    }

    private static boolean inside(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && my >= y && mx < x + w && my < y + h;
    }
}
