package zombie.client.ui.pvz;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.EditWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.level.storage.LevelSummary;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Custom Plants vs. Zombies style Singleplayer world selector with full vanilla functionality: async world loading,
 * live search filter, double-click play, Create World, Edit World, Delete with PvZ confirmation modal, and the
 * dancing PvZ zombie on the right.
 */
public final class PvzSelectWorldScreen extends Screen implements UiLayer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/Worlds");
    private static final SimpleDateFormat DATE_FMT = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.ROOT);

    private final Screen parent;
    private final PvzZombieRenderer mascot = new PvzZombieRenderer();
    private final List<LevelSummary> allWorlds = new ArrayList<>();
    private final List<LevelSummary> filtered = new ArrayList<>();
    private final StringBuilder search = new StringBuilder();
    private final Anim scroll = new Anim(0f, 14f);

    private boolean loading = true;
    private boolean searchFocused;
    private float caretTime;
    private int selectedIndex = -1;
    private float age;
    private boolean confirmDelete;
    private String errorMsg = "";

    private float screenW = 960f;
    private float screenH = 540f;
    private float panelX, panelY, panelW, panelH;
    private float listX, listY, listW, listH;
    private float contentHeight;
    private long lastClickMs;
    private int lastClickIndex = -1;

    public PvzSelectWorldScreen(Screen parent) {
        super(Text.literal("Одиночная игра"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        loadWorlds();
    }

    private void loadWorlds() {
        if (this.client == null) {
            return;
        }
        loading = true;
        errorMsg = "";
        allWorlds.clear();
        filtered.clear();
        selectedIndex = -1;
        try {
            LevelStorage storage = this.client.getLevelStorage();
            LevelStorage.LevelList list = storage.getLevelList();
            if (list.isEmpty()) {
                loading = false;
                return;
            }
            storage.loadSummaries(list).thenAcceptAsync(summaries -> {
                allWorlds.clear();
                allWorlds.addAll(summaries);
                allWorlds.sort(Comparator.comparingLong(LevelSummary::getLastPlayed).reversed());
                applyFilter();
                loading = false;
            }, this.client).exceptionally(t -> {
                LOGGER.warn("Failed to load world list: {}", t.toString());
                errorMsg = "Не удалось прочитать список миров";
                loading = false;
                return null;
            });
        } catch (Throwable t) {
            LOGGER.warn("Failed to scan worlds: {}", t.toString());
            errorMsg = "Ошибка чтения папки saves";
            loading = false;
        }
    }

    private void applyFilter() {
        LevelSummary prev = selected();
        filtered.clear();
        String q = search.toString().trim().toLowerCase(Locale.ROOT);
        for (LevelSummary s : allWorlds) {
            if (q.isEmpty()
                    || s.getDisplayName().toLowerCase(Locale.ROOT).contains(q)
                    || s.getName().toLowerCase(Locale.ROOT).contains(q)) {
                filtered.add(s);
            }
        }
        selectedIndex = -1;
        if (prev != null) {
            for (int i = 0; i < filtered.size(); i++) {
                if (filtered.get(i).getName().equals(prev.getName())) {
                    selectedIndex = i;
                    break;
                }
            }
        }
        if (selectedIndex < 0 && !filtered.isEmpty()) {
            selectedIndex = 0;
        }
    }

    private LevelSummary selected() {
        return (selectedIndex >= 0 && selectedIndex < filtered.size()) ? filtered.get(selectedIndex) : null;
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
        caretTime += dt;
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();

        PvzTheme.drawBackdrop(c, screenW, screenH, age, mx, my, 0.34f);

        float enter = Easing.outCubic(Math.min(1f, age / 0.32f));
        panelX = Math.max(22f, screenW * 0.04f);
        panelY = 26f;
        panelW = Math.min(560f, screenW * 0.62f);
        panelH = screenH - 52f;

        c.pushAlpha(enter);
        c.pushTranslate((1f - enter) * -28f, 0f);
        PvzTheme.drawPanel(c, panelX, panelY, panelW, panelH, "ОДИНОЧНАЯ ИГРА", Icons.PLAY);

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;

        // search bar + refresh
        float sw = iw - 36f;
        PvzTheme.drawTextField(c, ix, y, sw, 28f, search.toString(), "Поиск мира по названию…",
                searchFocused, PvzTheme.inside(mx, my, ix, y, sw, 28f) ? 1f : 0f, caretTime, false);
        PvzTheme.drawWoodButton(c, ix + sw + 6f, y, 30f, 28f, "", Icons.REFRESH,
                PvzTheme.inside(mx, my, ix + sw + 6f, y, 30f, 28f) ? 1f : 0f, 0f, true, 3);
        y += 36f;

        // worlds list
        listX = ix;
        listY = y;
        listW = iw;
        listH = Math.max(80f, panelY + panelH - 86f - listY);
        float rowH = 54f;
        float rowGap = 7f;
        contentHeight = Math.max(0f, filtered.size() * (rowH + rowGap) - rowGap);
        float maxScroll = Math.max(0f, contentHeight - listH);
        scroll.target(Math.max(0f, Math.min(maxScroll, scroll.target())));
        float sc = scroll.update(dt);

        c.pushClip(listX - 2f, listY, listW + 4f, listH);
        if (loading) {
            c.textCentered(Fonts.TEXT_BOLD, "Сканируем газоны…", listX + listW * 0.5f, listY + listH * 0.45f, 10.5f,
                    PvzTheme.LIME_GLOW);
        } else if (!errorMsg.isEmpty()) {
            c.textCentered(Fonts.TEXT_BOLD, errorMsg, listX + listW * 0.5f, listY + listH * 0.45f, 10f,
                    PvzTheme.DANGER);
        } else if (filtered.isEmpty()) {
            c.textCentered(Fonts.TEXT_BOLD,
                    allWorlds.isEmpty() ? "Миров пока нет — создайте свой первый!" : "Миры не найдены",
                    listX + listW * 0.5f, listY + listH * 0.45f, 10f, PvzTheme.MUTED_TEXT);
        } else {
            float ry = listY - sc;
            for (int i = 0; i < filtered.size(); i++) {
                if (ry + rowH >= listY - 8f && ry <= listY + listH + 8f) {
                    drawWorldRow(c, filtered.get(i), listX, ry, listW - 10f, rowH, i == selectedIndex,
                            PvzTheme.inside(mx, my, listX, ry, listW - 10f, rowH));
                }
                ry += rowH + rowGap;
            }
        }
        c.popClip();
        PvzTheme.drawScrollbar(c, listX + listW - 5f, listY, listH, sc, contentHeight, listH);

        // action button rows
        LevelSummary sel = selected();
        boolean hasSel = sel != null;
        float row1Y = panelY + panelH - 76f;
        float row2Y = panelY + panelH - 42f;
        float bw2 = (iw - 8f) * 0.5f;
        PvzTheme.drawWoodButton(c, ix, row1Y, bw2, 30f, "Играть в мир", Icons.PLAY,
                PvzTheme.inside(mx, my, ix, row1Y, bw2, 30f) ? 1f : 0f, 0f, hasSel && sel.isSelectable(), 1);
        PvzTheme.drawWoodButton(c, ix + bw2 + 8f, row1Y, bw2, 30f, "Создать новый мир", Icons.ADD,
                PvzTheme.inside(mx, my, ix + bw2 + 8f, row1Y, bw2, 30f) ? 1f : 0f, 0f, true, 0);

        float bw3 = (iw - 16f) / 3f;
        PvzTheme.drawWoodButton(c, ix, row2Y, bw3, 30f, "Изменить", Icons.EDIT,
                PvzTheme.inside(mx, my, ix, row2Y, bw3, 30f) ? 1f : 0f, 0f, hasSel && sel.isEditable(), 3);
        PvzTheme.drawWoodButton(c, ix + bw3 + 8f, row2Y, bw3, 30f, "Удалить", Icons.DELETE,
                PvzTheme.inside(mx, my, ix + bw3 + 8f, row2Y, bw3, 30f) ? 1f : 0f, 0f, hasSel && sel.isDeletable(), 2);
        PvzTheme.drawWoodButton(c, ix + (bw3 + 8f) * 2f, row2Y, bw3, 30f, "Назад", Icons.PREV,
                PvzTheme.inside(mx, my, ix + (bw3 + 8f) * 2f, row2Y, bw3, 30f) ? 1f : 0f, 0f, true, 3);

        c.popTransform();
        c.popAlpha();

        // right mascot zombie
        float rightSpace = screenW - (panelX + panelW);
        if (rightSpace > 180f) {
            float zX = panelX + panelW + rightSpace * 0.52f;
            float zY = screenH * 0.82f;
            float zScale = Math.max(0.75f, Math.min(1.22f, screenH / 470f));
            mascot.render(c, zX, zY, zScale, mx, my, dt);
        }

        if (confirmDelete && sel != null) {
            drawDeleteModal(c, sel, mx, my);
        }
    }

    private void drawWorldRow(Canvas c, LevelSummary s, float x, float y, float w, float h, boolean sel, boolean hov) {
        Shape card = Shape.rect(x, y, w, h, 9f);
        c.gradientV(card,
                sel ? 0xFF314D2C : (hov ? 0xFF324038 : 0xFF26302B),
                sel ? 0xFF1E3219 : 0xFF1A221D);
        c.stroke(card, sel ? 1.8f : 1.3f,
                Colors.alpha(sel ? PvzTheme.LIME_GLOW : (hov ? PvzTheme.GRASS_BRIGHT : PvzTheme.OUTLINE),
                        sel ? 0.9f : (hov ? 0.55f : 0.8f)));

        // world grass-block badge icon
        float ic = x + 26f;
        float icy = y + h * 0.5f;
        Shape sq = Shape.rect(x + 9f, icy - 17f, 34f, 34f, 7f);
        c.gradientV(sq, 0xFF5D3A1F, 0xFF3B2413);
        c.rect(x + 9f, icy - 17f, 34f, 10f, 5f, s.isHardcore() ? PvzTheme.DANGER : PvzTheme.GRASS_BRIGHT);
        c.stroke(sq, 1.5f, PvzTheme.OUTLINE);
        c.icon(Icons.CUBE, ic, icy + 3f, 14f, Colors.alpha(PvzTheme.BONE_TEXT, 0.85f));

        float tx = x + 52f;
        float avail = w - 150f;
        c.text(Fonts.DISPLAY, PvzTheme.ellipsize(Fonts.DISPLAY, s.getDisplayName(), 11.4f, avail),
                tx, y + 15.5f, 11.4f, sel ? PvzTheme.LIME_GLOW : PvzTheme.BONE_TEXT);

        String date = s.getLastPlayed() > 0L ? DATE_FMT.format(new Date(s.getLastPlayed())) : "—";
        c.text(Fonts.TEXT, PvzTheme.ellipsize(Fonts.TEXT, s.getName() + "  |  " + date, 8.2f, avail),
                tx, y + 29.5f, 8.2f, PvzTheme.MUTED_TEXT);

        String modeLabel = modeRu(s.getGameMode(), s.isHardcore());
        String ver = s.getVersion().getString();
        c.text(Fonts.TEXT_BOLD, modeLabel + (s.hasCheats() ? "  |  Читы" : "") + "  |  " + ver,
                tx, y + 42f, 8.0f, s.isHardcore() ? PvzTheme.DANGER : PvzTheme.GOLD);

        if (sel) {
            PvzTheme.drawBadge(c, x + w - 10f, icy, "ВЫБРАН", PvzTheme.LIME_GLOW, true);
        }
    }

    private void drawDeleteModal(Canvas c, LevelSummary sel, float mx, float my) {
        c.rect(0f, 0f, screenW, screenH, 0f, Colors.alpha(0xFF030805, 0.68f));
        float mw = 340f, mh = 152f;
        float mx0 = (screenW - mw) * 0.5f;
        float my0 = (screenH - mh) * 0.5f;
        PvzTheme.drawPanel(c, mx0, my0, mw, mh, "УДАЛЕНИЕ МИРА", Icons.WARNING);
        c.textCentered(Fonts.TEXT_BOLD, "Удалить «" + sel.getDisplayName() + "»?",
                screenW * 0.5f, my0 + 64f, 10.6f, PvzTheme.BONE_TEXT);
        c.textCentered(Fonts.TEXT, "Мир исчезнет с газона навсегда.",
                screenW * 0.5f, my0 + 82f, 8.8f, PvzTheme.MUTED_TEXT);
        float bw = 132f;
        float by = my0 + mh - 42f;
        PvzTheme.drawWoodButton(c, mx0 + 24f, by, bw, 30f, "Удалить", Icons.DELETE,
                PvzTheme.inside(mx, my, mx0 + 24f, by, bw, 30f) ? 1f : 0f, 0f, true, 2);
        PvzTheme.drawWoodButton(c, mx0 + mw - 24f - bw, by, bw, 30f, "Отмена", Icons.CLOSE,
                PvzTheme.inside(mx, my, mx0 + mw - 24f - bw, by, bw, 30f) ? 1f : 0f, 0f, true, 3);
    }

    private static String modeRu(GameMode mode, boolean hardcore) {
        if (hardcore) {
            return "Хардкор";
        }
        if (mode == null) {
            return "Выживание";
        }
        return switch (mode) {
            case CREATIVE -> "Творческий";
            case ADVENTURE -> "Приключение";
            case SPECTATOR -> "Наблюдатель";
            default -> "Выживание";
        };
    }

    private void playSelected() {
        LevelSummary s = selected();
        if (s == null || this.client == null || !s.isSelectable()) {
            return;
        }
        this.client.createIntegratedServerLoader().start(s.getName(), () -> this.client.setScreen(this));
    }

    private void editSelected() {
        LevelSummary s = selected();
        if (s == null || this.client == null || !s.isEditable()) {
            return;
        }
        try {
            LevelStorage.Session session = this.client.getLevelStorage().createSession(s.getName());
            EditWorldScreen.create(this.client, session, saved -> {
                try {
                    session.close();
                } catch (Exception ignored) {
                }
                this.client.setScreen(this);
                loadWorlds();
            });
        } catch (Exception e) {
            LOGGER.warn("Could not edit world {}: {}", s.getName(), e.toString());
        }
    }

    private void deleteSelected() {
        LevelSummary s = selected();
        if (s == null || this.client == null) {
            return;
        }
        try (LevelStorage.Session session = this.client.getLevelStorage().createSession(s.getName())) {
            java.nio.file.Path dir = session.getDirectory().path();
            session.close();
            if (java.nio.file.Files.exists(dir)) {
                try (var stream = java.nio.file.Files.walk(dir)) {
                    stream.sorted(Comparator.reverseOrder()).forEach(p -> {
                        try {
                            java.nio.file.Files.deleteIfExists(p);
                        } catch (Exception ignored) {
                        }
                    });
                }
            }
        } catch (Exception e) {
            LOGGER.warn("Could not delete world {}: {}", s.getName(), e.toString());
        }
        confirmDelete = false;
        loadWorlds();
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        if (confirmDelete) {
            float mw = 340f, mh = 152f;
            float mx0 = (screenW - mw) * 0.5f;
            float my0 = (screenH - mh) * 0.5f;
            float bw = 132f;
            float by = my0 + mh - 42f;
            if (PvzTheme.inside(mx, my, mx0 + 24f, by, bw, 30f)) {
                deleteSelected();
                return true;
            }
            if (PvzTheme.inside(mx, my, mx0 + mw - 24f - bw, by, bw, 30f)) {
                confirmDelete = false;
                return true;
            }
            return true;
        }

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;
        float sw = iw - 36f;
        if (PvzTheme.inside(mx, my, ix, y, sw, 28f)) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        searchFocused = false;
        if (PvzTheme.inside(mx, my, ix + sw + 6f, y, 30f, 28f)) {
            loadWorlds();
            return true;
        }

        if (PvzTheme.inside(mx, my, listX, listY, listW, listH)) {
            float ry = listY - scroll.get();
            float rowH = 54f, rowGap = 7f;
            for (int i = 0; i < filtered.size(); i++) {
                if (PvzTheme.inside(mx, my, listX, ry, listW - 10f, rowH)) {
                    long now = System.currentTimeMillis();
                    if (i == lastClickIndex && now - lastClickMs < 350L) {
                        selectedIndex = i;
                        playSelected();
                    } else {
                        selectedIndex = i;
                        lastClickIndex = i;
                        lastClickMs = now;
                    }
                    return true;
                }
                ry += rowH + rowGap;
            }
        }

        LevelSummary sel = selected();
        float row1Y = panelY + panelH - 76f;
        float row2Y = panelY + panelH - 42f;
        float bw2 = (iw - 8f) * 0.5f;
        if (PvzTheme.inside(mx, my, ix, row1Y, bw2, 30f) && sel != null && sel.isSelectable()) {
            playSelected();
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + bw2 + 8f, row1Y, bw2, 30f)) {
            CreateWorldScreen.show(this.client, () -> this.client.setScreen(this));
            return true;
        }

        float bw3 = (iw - 16f) / 3f;
        if (PvzTheme.inside(mx, my, ix, row2Y, bw3, 30f) && sel != null && sel.isEditable()) {
            editSelected();
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + bw3 + 8f, row2Y, bw3, 30f) && sel != null && sel.isDeletable()) {
            confirmDelete = true;
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + (bw3 + 8f) * 2f, row2Y, bw3, 30f)) {
            this.client.setScreen(parent);
            return true;
        }

        if (mascot.onClick(mx, my)) {
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (!confirmDelete) {
            scroll.target(scroll.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (searchFocused && !confirmDelete && search.length() < 32 && input.codepoint() >= 32) {
            search.appendCodePoint(input.codepoint());
            applyFilter();
            return true;
        }
        return super.charTyped(input);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (key == GLFW.GLFW_KEY_ESCAPE && this.client != null) {
            if (confirmDelete) {
                confirmDelete = false;
            } else {
                this.client.setScreen(parent);
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_BACKSPACE && searchFocused && search.length() > 0) {
            search.deleteCharAt(search.length() - 1);
            applyFilter();
            return true;
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            if (!confirmDelete && !searchFocused) {
                playSelected();
                return true;
            }
        }
        return super.keyPressed(input);
    }
}
