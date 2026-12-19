package zombie.client.ui.pvz;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.MultiplayerServerListPinger;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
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

import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Custom Plants vs. Zombies style Multiplayer server browser with real {@link ServerList} persistence, background
 * {@link MultiplayerServerListPinger} pings, search filter, double-click connect, inline PvZ modals for Add / Edit /
 * Direct Connect / Delete confirmation, and the live dancing PvZ zombie on the right.
 */
public final class PvzMultiplayerScreen extends Screen implements UiLayer {
    private static final Logger LOGGER = LoggerFactory.getLogger("Zombie/Servers");

    private enum Modal { NONE, ADD, EDIT, DIRECT, DELETE }

    private final Screen parent;
    private final PvzZombieRenderer zombie = new PvzZombieRenderer();
    private final MultiplayerServerListPinger pinger = new MultiplayerServerListPinger();
    private ServerList serverList;
    private final List<ServerInfo> filtered = new ArrayList<>();
    private final StringBuilder search = new StringBuilder();
    private final Anim scroll = new Anim(0f, 14f);

    private boolean searchFocused;
    private int selectedIndex = -1;
    private float age;
    private float caretTime;
    private long lastClickMs;
    private int lastClickIndex = -1;

    // modal state
    private Modal modal = Modal.NONE;
    private final StringBuilder fieldName = new StringBuilder();
    private final StringBuilder fieldAddr = new StringBuilder();
    private int modalFocus = 1; // 1 = name, 2 = addr
    private ServerInfo editingServer;

    private float screenW = 960f;
    private float screenH = 540f;
    private float panelX, panelY, panelW, panelH;
    private float listX, listY, listW, listH;
    private float contentHeight;

    public PvzMultiplayerScreen(Screen parent) {
        super(Text.literal("Сетевая игра"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        if (this.client == null) {
            return;
        }
        if (serverList == null) {
            serverList = new ServerList(this.client);
            serverList.loadFile();
        }
        rebuildAndPing(true);
    }

    @Override
    public void tick() {
        pinger.tick();
    }

    @Override
    public void removed() {
        pinger.cancel();
    }

    private void rebuildAndPing(boolean ping) {
        filtered.clear();
        String q = search.toString().trim().toLowerCase(Locale.ROOT);
        if (serverList != null) {
            for (int i = 0; i < serverList.size(); i++) {
                ServerInfo info = serverList.get(i);
                if (q.isEmpty()
                        || info.name.toLowerCase(Locale.ROOT).contains(q)
                        || info.address.toLowerCase(Locale.ROOT).contains(q)) {
                    filtered.add(info);
                }
            }
        }
        if (selectedIndex >= filtered.size()) {
            selectedIndex = filtered.size() - 1;
        }
        if (selectedIndex < 0 && !filtered.isEmpty()) {
            selectedIndex = 0;
        }
        if (ping && serverList != null) {
            pinger.cancel();
            for (int i = 0; i < serverList.size(); i++) {
                pingOne(serverList.get(i));
            }
        }
    }

    private void pingOne(ServerInfo info) {
        info.ping = -1L;
        info.label = Text.literal("Пингуем…");
        new Thread(() -> {
            try {
                pinger.add(info, () -> {
                }, () -> {
                }, net.minecraft.network.NetworkingBackend.remote(false));
            } catch (UnknownHostException e) {
                info.ping = -1L;
                info.label = Text.literal("Сервер не найден");
            } catch (Throwable t) {
                LOGGER.debug("Ping failed for {}: {}", info.address, t.toString());
                info.ping = -1L;
                info.label = Text.literal("Нет соединения");
            }
        }, "Zombie-Ping-" + info.name).start();
    }

    private ServerInfo selected() {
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
        panelW = Math.min(570f, screenW * 0.63f);
        panelH = screenH - 52f;

        c.pushAlpha(enter);
        c.pushTranslate((1f - enter) * -28f, 0f);
        PvzTheme.drawPanel(c, panelX, panelY, panelW, panelH, "СЕТЕВАЯ ИГРА", Icons.SERVER);

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;

        float sw = iw - 140f;
        PvzTheme.drawTextField(c, ix, y, sw, 28f, search.toString(), "Поиск сервера…",
                searchFocused && modal == Modal.NONE, PvzTheme.inside(mx, my, ix, y, sw, 28f) ? 1f : 0f,
                caretTime, false);
        PvzTheme.drawWoodButton(c, ix + sw + 6f, y, 96f, 28f, "По адресу", Icons.BOLT,
                PvzTheme.inside(mx, my, ix + sw + 6f, y, 96f, 28f) ? 1f : 0f, 0f, true, 0);
        PvzTheme.drawWoodButton(c, ix + sw + 108f, y, 32f, 28f, "", Icons.REFRESH,
                PvzTheme.inside(mx, my, ix + sw + 108f, y, 32f, 28f) ? 1f : 0f, 0f, true, 3);
        y += 36f;

        listX = ix;
        listY = y;
        listW = iw;
        listH = Math.max(80f, panelY + panelH - 86f - listY);
        float rowH = 54f;
        float rowGap = 7f;
        contentHeight = Math.max(0f, filtered.size() * (rowH + rowGap) - rowGap);
        float maxScroll = Math.max(0f, contentHeight - listH);
        scroll.target(Math.max(0f, Math.min(maxScroll, scroll.target())));
        float sc = scroll.step(dt);

        c.pushClip(listX - 2f, listY, listW + 4f, listH);
        if (filtered.isEmpty()) {
            c.textCentered(Fonts.TEXT_BOLD,
                    (serverList == null || serverList.size() == 0)
                            ? "Список серверов пуст — добавьте первый или подключитесь по адресу!"
                            : "Серверы не найдены",
                    listX + listW * 0.5f, listY + listH * 0.45f, 9.6f, PvzTheme.MUTED_TEXT);
        } else {
            float ry = listY - sc;
            for (int i = 0; i < filtered.size(); i++) {
                if (ry + rowH >= listY - 8f && ry <= listY + listH + 8f) {
                    drawServerRow(c, filtered.get(i), listX, ry, listW - 10f, rowH, i == selectedIndex,
                            modal == Modal.NONE && PvzTheme.inside(mx, my, listX, ry, listW - 10f, rowH));
                }
                ry += rowH + rowGap;
            }
        }
        c.popClip();
        PvzTheme.drawScrollbar(c, listX + listW - 5f, listY, listH, sc, contentHeight, listH);

        // bottom buttons
        ServerInfo sel = selected();
        boolean hasSel = sel != null;
        float row1Y = panelY + panelH - 76f;
        float row2Y = panelY + panelH - 42f;
        float bw2 = (iw - 8f) * 0.5f;
        PvzTheme.drawWoodButton(c, ix, row1Y, bw2, 30f, "Подключиться", Icons.PLAY,
                PvzTheme.inside(mx, my, ix, row1Y, bw2, 30f) ? 1f : 0f, 0f, hasSel, 1);
        PvzTheme.drawWoodButton(c, ix + bw2 + 8f, row1Y, bw2, 30f, "Добавить сервер", Icons.ADD,
                PvzTheme.inside(mx, my, ix + bw2 + 8f, row1Y, bw2, 30f) ? 1f : 0f, 0f, true, 0);

        float bw3 = (iw - 16f) / 3f;
        PvzTheme.drawWoodButton(c, ix, row2Y, bw3, 30f, "Изменить", Icons.EDIT,
                PvzTheme.inside(mx, my, ix, row2Y, bw3, 30f) ? 1f : 0f, 0f, hasSel, 3);
        PvzTheme.drawWoodButton(c, ix + bw3 + 8f, row2Y, bw3, 30f, "Удалить", Icons.DELETE,
                PvzTheme.inside(mx, my, ix + bw3 + 8f, row2Y, bw3, 30f) ? 1f : 0f, 0f, hasSel, 2);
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
            zombie.render(c, zX, zY, zScale, mx, my, dt);
        }

        if (modal != Modal.NONE) {
            drawModal(c, mx, my);
        }
    }

    private void drawServerRow(Canvas c, ServerInfo info, float x, float y, float w, float h, boolean sel, boolean hov) {
        Shape card = Shape.rect(x, y, w, h, 9f);
        c.gradientV(card,
                sel ? 0xFF314D2C : (hov ? 0xFF324038 : 0xFF26302B),
                sel ? 0xFF1E3219 : 0xFF1A221D);
        c.stroke(card, sel ? 1.8f : 1.3f,
                Colors.alpha(sel ? PvzTheme.LIME_GLOW : (hov ? PvzTheme.GRASS_BRIGHT : PvzTheme.OUTLINE),
                        sel ? 0.9f : (hov ? 0.55f : 0.8f)));

        float icy = y + h * 0.5f;
        Shape badge = Shape.rect(x + 9f, icy - 17f, 34f, 34f, 8f);
        c.gradientV(badge, PvzTheme.STONE_MID, PvzTheme.STONE_DARK);
        c.stroke(badge, 1.5f, PvzTheme.OUTLINE);
        int pingCol = info.ping < 0 ? PvzTheme.MUTED_TEXT
                : info.ping < 80 ? PvzTheme.LIME_GLOW
                : info.ping < 180 ? PvzTheme.GOLD : PvzTheme.DANGER;
        c.icon(Icons.SIGNAL, x + 26f, icy, 15f, pingCol);

        float tx = x + 52f;
        float avail = w - 150f;
        c.text(Fonts.DISPLAY, PvzTheme.ellipsize(Fonts.DISPLAY, info.name, 11.2f, avail),
                tx, y + 15.5f, 11.2f, sel ? PvzTheme.LIME_GLOW : PvzTheme.BONE_TEXT);
        String motd = info.label == null ? "" : Formatting.strip(info.label.getString());
        if (motd == null) {
            motd = "";
        }
        motd = motd.replace('\n', ' ').trim();
        c.text(Fonts.TEXT, PvzTheme.ellipsize(Fonts.TEXT, motd.isEmpty() ? info.address : motd, 8.2f, avail),
                tx, y + 29.5f, 8.2f, PvzTheme.MUTED_TEXT);
        c.text(Fonts.TEXT_BOLD, PvzTheme.ellipsize(Fonts.TEXT_BOLD, info.address, 8.0f, avail),
                tx, y + 42f, 8.0f, Colors.alpha(PvzTheme.INFO, 0.9f));

        String pingStr = info.ping >= 0 ? info.ping + " мс" : "—";
        c.textRight(Fonts.TEXT_BOLD, pingStr, x + w - 12f, y + 17f, 9.0f, pingCol);
        if (info.playerCountLabel != null) {
            String players = Formatting.strip(info.playerCountLabel.getString());
            if (players != null && !players.isEmpty()) {
                c.textRight(Fonts.TEXT, players, x + w - 12f, y + 34f, 8.2f, PvzTheme.BONE_TEXT);
            }
        }
    }

    private void drawModal(Canvas c, float mx, float my) {
        c.rect(0f, 0f, screenW, screenH, 0f, Colors.alpha(0xFF030805, 0.70f));
        float mw = 360f;
        float mh = modal == Modal.DELETE ? 152f : (modal == Modal.DIRECT ? 168f : 210f);
        float mx0 = (screenW - mw) * 0.5f;
        float my0 = (screenH - mh) * 0.5f;
        String title = switch (modal) {
            case ADD -> "ДОБАВИТЬ СЕРВЕР";
            case EDIT -> "ИЗМЕНИТЬ СЕРВЕР";
            case DIRECT -> "ПОДКЛЮЧЕНИЕ ПО АДРЕСУ";
            default -> "УДАЛИТЬ СЕРВЕР";
        };
        PvzTheme.drawPanel(c, mx0, my0, mw, mh, title, modal == Modal.DELETE ? Icons.WARNING : Icons.SERVER);
        float ix = mx0 + 22f;
        float iw = mw - 44f;
        float by = my0 + mh - 42f;
        float bw = (iw - 10f) * 0.5f;

        if (modal == Modal.DELETE) {
            String name = editingServer != null ? editingServer.name : "";
            c.textCentered(Fonts.TEXT_BOLD, "Удалить «" + name + "»?", screenW * 0.5f, my0 + 68f, 10.6f,
                    PvzTheme.BONE_TEXT);
            PvzTheme.drawWoodButton(c, ix, by, bw, 30f, "Удалить", Icons.DELETE,
                    PvzTheme.inside(mx, my, ix, by, bw, 30f) ? 1f : 0f, 0f, true, 2);
            PvzTheme.drawWoodButton(c, ix + bw + 10f, by, bw, 30f, "Отмена", Icons.CLOSE,
                    PvzTheme.inside(mx, my, ix + bw + 10f, by, bw, 30f) ? 1f : 0f, 0f, true, 3);
            return;
        }

        float fy = my0 + 50f;
        if (modal != Modal.DIRECT) {
            c.text(Fonts.TEXT_BOLD, "Название", ix, fy + 6f, 8.8f, PvzTheme.MUTED_TEXT);
            PvzTheme.drawTextField(c, ix, fy + 15f, iw, 28f, fieldName.toString(), "Мой сервер",
                    modalFocus == 1, PvzTheme.inside(mx, my, ix, fy + 15f, iw, 28f) ? 1f : 0f, caretTime, false);
            fy += 50f;
        }
        c.text(Fonts.TEXT_BOLD, "IP / Адрес", ix, fy + 6f, 8.8f, PvzTheme.MUTED_TEXT);
        PvzTheme.drawTextField(c, ix, fy + 15f, iw, 28f, fieldAddr.toString(), "play.example.com",
                modalFocus == 2, PvzTheme.inside(mx, my, ix, fy + 15f, iw, 28f) ? 1f : 0f, caretTime, false);

        String okLabel = modal == Modal.DIRECT ? "Войти" : "Сохранить";
        boolean canOk = fieldAddr.toString().trim().length() > 0;
        PvzTheme.drawWoodButton(c, ix, by, bw, 30f, okLabel, Icons.CHECK,
                PvzTheme.inside(mx, my, ix, by, bw, 30f) ? 1f : 0f, 0f, canOk, 1);
        PvzTheme.drawWoodButton(c, ix + bw + 10f, by, bw, 30f, "Отмена", Icons.CLOSE,
                PvzTheme.inside(mx, my, ix + bw + 10f, by, bw, 30f) ? 1f : 0f, 0f, true, 3);
    }

    private void connectTo(ServerInfo info) {
        if (info == null || this.client == null) {
            return;
        }
        pinger.cancel();
        ConnectScreen.connect(this, this.client, ServerAddress.parse(info.address), info, false, null);
    }

    private void openModal(Modal m, ServerInfo target) {
        modal = m;
        editingServer = target;
        fieldName.setLength(0);
        fieldAddr.setLength(0);
        if (m == Modal.EDIT && target != null) {
            fieldName.append(target.name);
            fieldAddr.append(target.address);
            modalFocus = 1;
        } else if (m == Modal.ADD) {
            fieldName.append("Сервер PvZ");
            modalFocus = 2;
        } else if (m == Modal.DIRECT) {
            modalFocus = 2;
        }
        caretTime = 0f;
    }

    private void confirmModal() {
        String addr = fieldAddr.toString().trim();
        String name = fieldName.toString().trim();
        if (name.isEmpty()) {
            name = addr;
        }
        switch (modal) {
            case ADD -> {
                if (addr.isEmpty() || serverList == null) {
                    return;
                }
                ServerInfo info = new ServerInfo(name, addr, ServerInfo.ServerType.OTHER);
                serverList.add(info, false);
                serverList.saveFile();
                rebuildAndPing(true);
            }
            case EDIT -> {
                if (addr.isEmpty() || editingServer == null || serverList == null) {
                    return;
                }
                editingServer.name = name;
                editingServer.address = addr;
                serverList.saveFile();
                rebuildAndPing(true);
            }
            case DIRECT -> {
                if (addr.isEmpty()) {
                    return;
                }
                ServerInfo direct = new ServerInfo(addr, addr, ServerInfo.ServerType.OTHER);
                modal = Modal.NONE;
                connectTo(direct);
                return;
            }
            case DELETE -> {
                if (editingServer != null && serverList != null) {
                    serverList.remove(editingServer);
                    serverList.saveFile();
                    rebuildAndPing(false);
                }
            }
            default -> {
            }
        }
        modal = Modal.NONE;
        editingServer = null;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (click.button() != 0 || this.client == null) {
            return false;
        }
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        zombie.client.module.impl.Sounds.userInput();

        if (modal != Modal.NONE) {
            float mw = 360f;
            float mh = modal == Modal.DELETE ? 152f : (modal == Modal.DIRECT ? 168f : 210f);
            float mx0 = (screenW - mw) * 0.5f;
            float my0 = (screenH - mh) * 0.5f;
            float ix = mx0 + 22f, iw = mw - 44f, by = my0 + mh - 42f, bw = (iw - 10f) * 0.5f;
            if (modal != Modal.DELETE) {
                float fy = my0 + 50f;
                if (modal != Modal.DIRECT) {
                    if (PvzTheme.inside(mx, my, ix, fy + 15f, iw, 28f)) {
                        modalFocus = 1;
                        return true;
                    }
                    fy += 50f;
                }
                if (PvzTheme.inside(mx, my, ix, fy + 15f, iw, 28f)) {
                    modalFocus = 2;
                    return true;
                }
            }
            if (PvzTheme.inside(mx, my, ix, by, bw, 30f)) {
                confirmModal();
                return true;
            }
            if (PvzTheme.inside(mx, my, ix + bw + 10f, by, bw, 30f)) {
                modal = Modal.NONE;
                return true;
            }
            return true;
        }

        float ix = panelX + 20f;
        float iw = panelW - 40f;
        float y = panelY + 48f;
        float sw = iw - 140f;
        if (PvzTheme.inside(mx, my, ix, y, sw, 28f)) {
            searchFocused = true;
            caretTime = 0f;
            return true;
        }
        searchFocused = false;
        if (PvzTheme.inside(mx, my, ix + sw + 6f, y, 96f, 28f)) {
            openModal(Modal.DIRECT, null);
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + sw + 108f, y, 32f, 28f)) {
            rebuildAndPing(true);
            return true;
        }

        if (PvzTheme.inside(mx, my, listX, listY, listW, listH)) {
            float ry = listY - scroll.value();
            float rowH = 54f, rowGap = 7f;
            for (int i = 0; i < filtered.size(); i++) {
                if (PvzTheme.inside(mx, my, listX, ry, listW - 10f, rowH)) {
                    long now = System.currentTimeMillis();
                    if (i == lastClickIndex && now - lastClickMs < 350L) {
                        selectedIndex = i;
                        connectTo(filtered.get(i));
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

        ServerInfo sel = selected();
        float row1Y = panelY + panelH - 76f;
        float row2Y = panelY + panelH - 42f;
        float bw2 = (iw - 8f) * 0.5f;
        if (PvzTheme.inside(mx, my, ix, row1Y, bw2, 30f) && sel != null) {
            connectTo(sel);
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + bw2 + 8f, row1Y, bw2, 30f)) {
            openModal(Modal.ADD, null);
            return true;
        }

        float bw3 = (iw - 16f) / 3f;
        if (PvzTheme.inside(mx, my, ix, row2Y, bw3, 30f) && sel != null) {
            openModal(Modal.EDIT, sel);
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + bw3 + 8f, row2Y, bw3, 30f) && sel != null) {
            openModal(Modal.DELETE, sel);
            return true;
        }
        if (PvzTheme.inside(mx, my, ix + (bw3 + 8f) * 2f, row2Y, bw3, 30f)) {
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
        if (modal == Modal.NONE) {
            scroll.target(scroll.target() - (float) verticalAmount * 42f);
        }
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        int cp = input.codepoint();
        if (cp < 32) {
            return super.charTyped(input);
        }
        if (modal != Modal.NONE && modal != Modal.DELETE) {
            StringBuilder sb = (modalFocus == 1 && modal != Modal.DIRECT) ? fieldName : fieldAddr;
            if (sb.length() < 64) {
                sb.appendCodePoint(cp);
                caretTime = 0f;
                return true;
            }
            return true;
        }
        if (searchFocused && search.length() < 32) {
            search.appendCodePoint(cp);
            rebuildAndPing(false);
            return true;
        }
        return super.charTyped(input);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        int key = input.key();
        if (key == GLFW.GLFW_KEY_ESCAPE && this.client != null) {
            if (modal != Modal.NONE) {
                modal = Modal.NONE;
            } else {
                this.client.setScreen(parent);
            }
            return true;
        }
        if (key == GLFW.GLFW_KEY_TAB && (modal == Modal.ADD || modal == Modal.EDIT)) {
            modalFocus = modalFocus == 1 ? 2 : 1;
            return true;
        }
        if (key == GLFW.GLFW_KEY_BACKSPACE) {
            if (modal != Modal.NONE && modal != Modal.DELETE) {
                StringBuilder sb = (modalFocus == 1 && modal != Modal.DIRECT) ? fieldName : fieldAddr;
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    caretTime = 0f;
                    return true;
                }
            } else if (searchFocused && search.length() > 0) {
                search.deleteCharAt(search.length() - 1);
                rebuildAndPing(false);
                return true;
            }
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            if (modal != Modal.NONE) {
                confirmModal();
                return true;
            }
            if (!searchFocused) {
                connectTo(selected());
                return true;
            }
        }
        return super.keyPressed(input);
    }
}
