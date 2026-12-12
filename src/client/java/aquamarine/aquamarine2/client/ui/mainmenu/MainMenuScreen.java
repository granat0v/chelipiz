package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.account.AccountManager;
import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.ClickGuiModule;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.module.impl.Sounds;
import aquamarine.aquamarine2.client.render.AquaRenderer;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.UiLayer;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.cursor.Cursor;
import net.minecraft.client.gui.cursor.StandardCursors;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** The Aquamarine title screen: centered 3D crystal controls over a generated aurora, with account management. */
public final class MainMenuScreen extends Screen implements UiLayer {
    static final int INK = 0xFFF2F4F8;
    static final int INK_DIM = 0xB8DCE5F4;
    static final int INK_FAINT = 0x70DCE5F4;
    static final int ERROR = 0xFFF2777A;

    private static final float INTRO_END = 6.55f;
    private static final float MENU_REVEAL_AT = 5.55f;
    private static final float LABEL_SIZE = 13.5f;
    private static final float ROW_H = 38f;
    private static final int ACCOUNT_ROWS = 5;
    private static final float ACCOUNT_W = 300f;

    private static final float[][] FLOWERS = {
            {0.045f, 0.72f, 0.62f}, {0.12f, 0.91f, 0.86f}, {0.22f, 0.66f, 0.56f},
            {0.285f, 0.88f, 0.72f}, {0.715f, 0.88f, 0.72f}, {0.78f, 0.66f, 0.56f},
            {0.88f, 0.91f, 0.82f}, {0.955f, 0.73f, 0.62f}
    };

    private final boolean fullIntro;
    private final List<Item> items = new ArrayList<>();
    private final Anim[] flowerHover = new Anim[FLOWERS.length];
    private final float[] flowerPulse = new float[FLOWERS.length];
    private final Note[] notes = new Note[24];
    private int nextNote;
    private int noteKind;

    private float age;
    private long sceneNanos;
    private float screenW = 960f;
    private float screenH = 540f;
    private float mouseX = -1000f;
    private float mouseY = -1000f;
    private int hoveredFlower = -1;
    private int hoveredItem = -1;
    private int focused = -1;
    private Cursor cursor = StandardCursors.ARROW;

    private float navX;
    private float navY;
    private float navW;
    private float navH;
    private float navItemH;
    private float navGap;
    private float chipX;
    private float chipY;
    private float chipW;
    private float chipH;
    private float creditsX;
    private float creditsY;
    private float creditsW;
    private float creditsH;
    private final Anim[] itemHover = new Anim[8];
    private final Anim accountOpen = new Anim(0f, 8f);
    private final Anim accountCloseHover = new Anim(0f, 14f);
    private final Anim accountScroll = new Anim(0f, 14f);
    private final Anim accountAddHover = new Anim(0f, 14f);
    private final Anim chipHover = new Anim(0f, 14f);
    private final Anim creditsHover = new Anim(0f, 14f);

    private boolean accountsOpen;
    private final StringBuilder field = new StringBuilder();
    private boolean fieldFocused;
    private float caret;
    private float shake;
    private String error;
    private int accountScrollRows;
    private float panelX;
    private float panelY;
    private float panelH;
    private float listTop;
    private float fieldY;
    private float closeX;
    private float closeY;
    private float accountListH;

    private static final class Item {
        final String label;
        final int icon;
        final Runnable action;
        final Text disabled;
        final Anim hover = new Anim(0f, 14f);
        float y;
        float width;

        Item(String label, int icon, Runnable action, Text disabled) {
            this.label = label;
            this.icon = icon;
            this.action = action;
            this.disabled = disabled;
        }
    }

    private static final class Note {
        float x, y, vx, vy, age, life, size, phase;
        int kind;
        int color;
    }

    public MainMenuScreen() {
        this(MenuIntroState.claim(replayIntroSetting()));
    }

    /** Kept as an explicit constructor for integrations that want to choose whether the intro should play. */
    public MainMenuScreen(boolean playIntro) {
        super(Text.translatable("narrator.screen.title"));
        this.fullIntro = playIntro;
        for (int i = 0; i < flowerHover.length; i++) {
            flowerHover[i] = new Anim(0f, 15f);
        }
        for (int i = 0; i < itemHover.length; i++) {
            itemHover[i] = new Anim(0f, 14f);
        }
    }

    private static boolean replayIntroSetting() {
        MainMenu menu = MainMenu.get();
        return menu != null && menu.fullIntro.isEnabled();
    }

    @Override
    protected void init() {
        items.clear();
        Text blocked = multiplayerDisabledText();
        items.add(new Item(Text.translatable("menu.singleplayer").getString(), Icons.CUBE,
                () -> client.setScreen(new SelectWorldScreen(this)), null));
        items.add(new Item(Text.translatable("menu.multiplayer").getString(), Icons.SERVER, () -> {
            Screen next = client.options.skipMultiplayerWarning ? new MultiplayerScreen(this)
                    : new MultiplayerWarningScreen(this);
            client.setScreen(next);
        }, blocked));
        if (FabricLoader.getInstance().isModLoaded("modmenu")) {
            items.add(new Item(Lang.t("Mods"), Icons.LAYERS, () -> {
                Screen screen = modsScreen();
                if (screen != null) {
                    client.setScreen(screen);
                }
            }, null));
        }
        items.add(new Item(Text.translatable("menu.options").getString(), Icons.SETTINGS,
                () -> client.setScreen(new OptionsScreen(this, client.options)), null));
        items.add(new Item(Text.translatable("menu.quit").getString(), Icons.POWER, () -> client.scheduleStop(), null));
        if (focused >= items.size()) {
            focused = -1;
        }
    }

    private Text multiplayerDisabledText() {
        if (client.isMultiplayerEnabled()) {
            return null;
        }
        if (client.isUsernameBanned()) {
            return Text.translatable("title.multiplayer.disabled.banned.name");
        }
        var ban = client.getMultiplayerBanDetails();
        if (ban != null) {
            return ban.expires() != null ? Text.translatable("title.multiplayer.disabled.banned.temporary")
                    : Text.translatable("title.multiplayer.disabled.banned.permanent");
        }
        return Text.translatable("title.multiplayer.disabled");
    }

    private Screen modsScreen() {
        try {
            Class<?> type = Class.forName("com.terraformersmc.modmenu.gui.ModsScreen");
            return (Screen) type.getConstructor(Screen.class).newInstance(this);
        } catch (ReflectiveOperationException | RuntimeException | LinkageError e) {
            return null;
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        // The panorama is replaced before the GUI pass by MenuBackdrop; no vanilla title art is drawn here.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        super.render(context, mouseX, mouseY, deltaTicks);
        context.setCursor(cursor);
    }

    /** Drawn under the vanilla GUI by MenuBackdrop. */
    void renderScene(Canvas c, float w, float h, float mx, float my, boolean interactive) {
        long now = System.nanoTime();
        float dt = sceneNanos == 0L ? 0f : Math.min(0.1f, Math.max(0f, (now - sceneNanos) / 1.0e9f));
        sceneNanos = now;
        age += dt;
        screenW = w;
        screenH = h;

        boolean intro = fullIntro && age < INTRO_END;
        if (intro) {
            MenuArt.drawIntro(c, w, h, age);
        } else {
            MenuArt.drawGarden(c, w, h, age, 1f);
        }

        float growth = intro ? Easing.outCubic(Easing.clamp01((age - 4.25f) / 1.25f)) : 1f;
        Menu3D.Scene models = Menu3D.begin(w, h, age);
        drawFlowers(models, w, h, mx, my, dt, growth, interactive && !intro);
        float unit = Math.min(w / 960f, h / 540f);
        if (intro) {
            float travel = Easing.clamp01((age - 0.35f) / 4.25f);
            float heroX = w * (1.08f - 1.16f * travel);
            float heroY = h * (0.8f - 0.36f * travel) - (float) Math.sin(Math.PI * travel) * h * 0.16f;
            float heroSize = (18f + 20f * Easing.outCubic(travel)) * unit;
            float introAlpha = Easing.clamp01((age - 0.2f) / 0.35f) * (1f - Easing.clamp01((age - 5.15f) / 0.9f));
            models.addFlower(heroX, heroY, 24f, heroSize, age * 0.45f, 0f, introAlpha, false);
            if (introAlpha > 0.01f) {
                models.addOrbit(heroX, heroY, 20f, heroSize * 1.28f, 1.1f, age * 0.35f,
                        0.35f, 0.2f, Colors.alpha(0xFF83EDE0, introAlpha * 0.75f));
            }
        } else {
            float bob = (float) Math.sin(age * 1.05f) * 3f * unit;
            float heroSize = 36f * unit;
            models.addOrbit(w * 0.5f, h * 0.333f + bob, -4f, heroSize * 1.55f, 1.1f,
                    age * 0.18f, 0.34f, 0.11f, 0xA95CDACC);
            models.addFlower(w * 0.5f, h * 0.333f + bob, 15f, heroSize,
                    age * 0.32f, hoveredFlower >= 0 ? 0.08f : 0f, 1f, false);
        }
        models.draw(c);
        updateAndDrawNotes(c, dt);

        float title = intro ? Easing.outCubic(Easing.clamp01((age - 5.0f) / 1.2f)) : 1f;
        MenuArt.drawTitle(c, w, h, age, title);
    }

    private void drawFlowers(Menu3D.Scene models, float w, float h, float mx, float my,
                             float dt, float growth, boolean interactive) {
        hoveredFlower = -1;
        float unit = Math.min(w / 960f, h / 540f);
        int hit = -1;
        if (interactive && growth > 0.86f) {
            for (int i = 0; i < FLOWERS.length; i++) {
                float[] f = FLOWERS[i];
                float x = w * f[0];
                float y = h * f[1];
                float size = (15f + f[2] * 12f) * unit;
                if ((mx - x) * (mx - x) + (my - y) * (my - y) <= size * size * 1.75f) {
                    hit = i;
                    break;
                }
            }
        }
        hoveredFlower = hit;
        for (int i = 0; i < FLOWERS.length; i++) {
            float[] f = FLOWERS[i];
            float x = w * f[0];
            float y = h * f[1];
            float size = (15f + f[2] * 12f) * unit;
            float hover = flowerHover[i].update(dt, i == hit ? 1f : 0f);
            flowerPulse[i] = Math.max(0f, flowerPulse[i] - dt * 1.45f);
            if (growth <= 0.001f) {
                continue;
            }
            float bloom = size * growth;
            float opacity = growth * (0.6f + 0.34f * f[2]);
            models.addFlower(x, y, -20f + i * 2.1f, bloom, age + i * 0.73f,
                    hover + flowerPulse[i] * 0.14f, opacity, true);
        }
    }

    private void updateAndDrawNotes(Canvas c, float dt) {
        Menu3D.Scene sparks = Menu3D.begin(screenW, screenH, age);
        for (Note note : notes) {
            if (note == null) {
                continue;
            }
            note.age += dt;
            if (note.age >= note.life) {
                continue;
            }
            note.x += note.vx * dt;
            note.y += note.vy * dt;
            note.vx *= (float) Math.exp(-dt * 0.7f);
            note.phase += dt * 2.8f;
            float t = note.age / note.life;
            float fade = Math.min(1f, note.age * 7f) * (1f - Easing.clamp01((t - 0.62f) / 0.38f));
            float sway = (float) Math.sin(note.phase) * note.size * 0.08f;
            float lean = (note.kind - 1.5f) * 0.18f;
            sparks.addGem(note.x + sway, note.y, 5f + note.kind * 1.5f,
                    note.size * 0.58f, note.size * (1.05f + note.kind * 0.12f), note.size * 0.48f,
                    note.phase * 0.16f, 0.12f + lean, note.phase * 0.1f,
                    Colors.alpha(note.color, fade));
        }
        sparks.draw(c);
    }

    private void emitNotes(int flower, float x, float y) {
        for (int i = 0; i < 4; i++) {
            Note note = new Note();
            note.x = x + (i - 1.5f) * 5f;
            note.y = y - 4f;
            note.vx = (i - 1.5f) * 10f + (float) Math.sin(age + i) * 3f;
            note.vy = -22f - i * 4f;
            note.age = 0f;
            note.life = 1.25f + i * 0.12f;
            note.size = 8f + (i % 3) * 1.4f;
            note.phase = i * 1.3f + flower * 0.7f;
            note.kind = (noteKind++ + flower + i) % 4;
            note.color = switch ((flower + i) % 4) {
                case 0 -> 0xFFE9F3FF;
                case 1 -> Colors.lerp(0xFFC9D9F6, Theme.accent, 0.42f);
                case 2 -> 0xFFFFE9BF;
                default -> 0xFFD8CCFF;
            };
            notes[nextNote++ % notes.length] = note;
        }
        flowerPulse[flower] = 1f;
        Sounds.menu(Sfx.TICK);
    }

    private float uiReveal() {
        float start = fullIntro && !introSkipped() ? MENU_REVEAL_AT : 0.12f;
        return Easing.outCubic(Easing.clamp01((age - start) / 0.68f));
    }

    private boolean introSkipped() {
        return fullIntro && age >= INTRO_END;
    }

    @Override
    public void renderUi(Canvas c, float mx, float my, float dt) {
        screenW = c.width() / AquaRenderer.uiScale();
        screenH = c.height() / AquaRenderer.uiScale();
        mouseX = mx;
        mouseY = my;
        cursor = StandardCursors.ARROW;
        if (MenuBackdrop.splashCovers()) {
            return;
        }
        float reveal = uiReveal();
        if (reveal <= 0.001f) {
            return;
        }
        caret += dt;
        shake = Math.max(0f, shake - dt * 2.4f);
        accountOpen.update(dt, accountsOpen ? 1f : 0f);
        float panel = Easing.inOutCubic(accountOpen.get());

        c.pushAlpha(reveal * (1f - panel * 0.22f));
        drawNavigation(c, dt, reveal > 0.55f);
        drawCorners(c, dt, reveal > 0.55f);
        c.popAlpha();
        if (panel > 0.001f) {
            c.pushAlpha(reveal * panel);
            drawAccountPanel(c, dt, panel > 0.55f);
            c.popAlpha();
        }
        if (hoveredFlower >= 0 && !accountsOpen) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private void drawNavigation(Canvas c, float dt, boolean live) {
        float reveal = uiReveal();
        float unit = Math.max(0.55f, Math.min(1.2f, Math.min(screenW / 960f, screenH / 540f)));
        float labelSize = LABEL_SIZE * unit;
        navItemH = Math.max(30f, 44f * unit);
        navGap = Math.max(4f, 7f * unit);
        float labelWidth = 0f;
        for (Item item : items) {
            labelWidth = Math.max(labelWidth, Fonts.TEXT_BOLD.width(item.label, labelSize));
        }
        navW = Math.min(screenW - 24f * unit, Math.max(270f * unit, labelWidth + 82f * unit));
        navH = items.isEmpty() ? 0f : items.size() * navItemH + (items.size() - 1) * navGap;
        navX = (screenW - navW) * 0.5f;
        float navTargetY = screenH * 0.64f - navH * 0.5f;
        float navMaxY = Math.max(8f, screenH - navH - 70f * Math.max(0.74f, unit));
        navY = Math.max(8f, Math.min(navMaxY, Math.max(150f * unit, navTargetY)));

        int over = -1;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            item.y = navY + i * (navItemH + navGap) + navItemH * 0.5f;
            item.width = navW;
            boolean insideButton = mouseX >= navX - 3f && mouseX <= navX + navW + 3f
                    && Math.abs(mouseY - item.y) <= navItemH * 0.5f + 3f;
            if (live && insideButton) {
                over = i;
            }
        }
        hoveredItem = over;
        int lit = over >= 0 ? over : focused;
        Menu3D.Scene models = Menu3D.begin(screenW, screenH, age);
        float cx = screenW * 0.5f;
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            float in = Easing.outCubic(Easing.clamp01((reveal - 0.1f * i) / 0.72f));
            float hv = itemHover[i].update(dt, i == lit ? 1f : 0f);
            boolean disabled = item.disabled != null;
            if (in > 0.001f) {
                float tiltX = over == i ? Math.max(-1f, Math.min(1f, (mouseX - cx) / Math.max(1f, navW * 0.5f))) : 0f;
                float tiltY = over == i ? Math.max(-1f, Math.min(1f, (mouseY - item.y) / Math.max(1f, navItemH * 0.5f))) : 0f;
                models.addButton(cx, item.y + (1f - in) * 11f, 5f, navW, navItemH,
                        hv, item.icon, disabled, tiltX, tiltY, in);
            }
        }
        models.draw(c);

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            float in = Easing.outCubic(Easing.clamp01((reveal - 0.1f * i) / 0.72f));
            if (in <= 0.001f) {
                continue;
            }
            float hv = itemHover[i].get();
            int textColor = item.disabled != null ? 0xFF8D9CAA : Colors.lerp(INK_DIM, 0xFFF4FFFF, hv * 0.78f);
            float y = item.y + (1f - in) * 11f;
            c.pushAlpha(in);
            for (int layer = 3; layer >= 1; layer--) {
                c.textCentered(Fonts.TEXT_BOLD, item.label, cx + layer * 0.42f, y + layer * 0.48f,
                        labelSize, Colors.lerp(0xFF07131F, 0xFF15394A, (3 - layer) * 0.1f));
            }
            c.textCentered(Fonts.TEXT_BOLD, item.label, cx, y, labelSize, textColor);
            c.popAlpha();
        }
        if (hoveredItem >= 0 && items.get(hoveredItem).disabled == null) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private void drawCorners(Canvas c, float dt, boolean live) {
        float cx = screenW * 0.5f;
        String name = AccountManager.INSTANCE.currentName();
        String sub = AccountManager.INSTANCE.originalActive() ? Lang.t("Launcher account") : Lang.t("Offline account");
        float unit = Math.max(0.74f, Math.min(1.2f, Math.min(screenW / 960f, screenH / 540f)));
        float accountTextW = Fonts.TEXT_BOLD.width(name, 11.5f * unit);
        chipW = Math.max(224f * unit, Math.min(318f * unit,
                accountTextW + Fonts.TEXT.width(sub, 9f * unit) + 88f * unit));
        chipX = cx - chipW * 0.5f;
        chipY = screenH - 62f * unit;
        chipH = 34f * unit;
        boolean onChip = live && inside(chipX, chipY, chipW, chipH);
        float hc = chipHover.update(dt, onChip ? 1f : 0f);
        Menu3D.Scene accountModel = Menu3D.begin(screenW, screenH, age);
        accountModel.addButton(cx, chipY + 17f * unit, 7f, chipW, 34f * unit,
                hc, Icons.USER, false, 0f, 0f, 1f);
        accountModel.addButtonIcon(Icons.EDIT, cx + chipW * 0.5f - 22f * unit, chipY + 17f * unit,
                17f, 11f * unit, hc, false, 0f, 0.08f, 0f);
        accountModel.draw(c);
        c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, 11.5f * unit, chipW - 70f * unit),
                cx + 7f * unit, chipY + 12f * unit, 11.5f * unit, INK);
        c.textCentered(Fonts.TEXT, sub, cx + 7f * unit, chipY + 25f * unit, 8.8f * unit,
                AccountManager.INSTANCE.originalActive() ? INK_FAINT : Colors.withAlpha(Theme.accent, 220));

        String credits = Text.translatable("title.credits").getString();
        float creditsTextW = Fonts.TEXT.width(credits, 9f * unit);
        creditsW = Math.max(112f * unit, creditsTextW + 32f * unit);
        creditsX = cx - creditsW * 0.5f;
        creditsY = screenH - 15f * unit;
        creditsH = 22f * unit;
        boolean onCredits = live && inside(creditsX, creditsY - creditsH * 0.5f, creditsW, creditsH);
        float ch = creditsHover.update(dt, onCredits ? 1f : 0f);
        Menu3D.Scene creditsModel = Menu3D.begin(screenW, screenH, age);
        creditsModel.addButton(cx, creditsY, 3f, creditsW, 21f * unit,
                ch * 0.75f, Icons.DIAMOND, false, 0f, 0f, 1f);
        creditsModel.draw(c);
        c.textCentered(Fonts.TEXT, credits, cx, creditsY, 8.8f * unit,
                Colors.lerp(INK_DIM, 0xFFFFFFFF, ch * 0.75f));
        if (onChip || onCredits) {
            cursor = StandardCursors.POINTING_HAND;
        }
    }

    private void drawAccountPanel(Canvas c, float dt, boolean live) {
        AccountManager am = AccountManager.INSTANCE;
        List<AccountManager.Account> saved = am.accounts();
        int rows = saved.size() + 1;
        int shown = Math.min(rows, ACCOUNT_ROWS);
        float headH = 54f;
        accountListH = shown * ROW_H;
        panelH = headH + accountListH + 14f + 36f + 38f;
        panelX = (screenW - ACCOUNT_W) * 0.5f;
        panelY = Math.max(16f, (screenH - panelH) * 0.5f);
        listTop = panelY + headH;
        accountScrollRows = Math.max(0, rows - ACCOUNT_ROWS);
        accountScroll.target(Math.min(accountScroll.target(), accountScrollRows));
        float offset = accountScroll.update(dt);
        fieldY = listTop + accountListH + 13f;
        float fieldW = ACCOUNT_W - 100f;
        float sx = (float) Math.sin(shake * 34f) * shake * 5f;
        float addX = panelX + 8f + fieldW + 7f;
        float addW = ACCOUNT_W - 16f - fieldW - 7f;
        boolean overAdd = live && inside(addX, fieldY, addW, 34f);
        float ha = accountAddHover.update(dt, overAdd ? 1f : 0f);

        closeX = panelX + ACCOUNT_W - 36f;
        closeY = panelY + 8f;
        boolean overClose = live && inside(closeX, closeY, 26f, 26f);
        float hc = accountCloseHover.update(dt, overClose ? 1f : 0f);
        if (overClose) {
            cursor = StandardCursors.POINTING_HAND;
        }

        Menu3D.Scene models = Menu3D.begin(screenW, screenH, age);
        models.addRoundedSlab(panelX + ACCOUNT_W * 0.5f, panelY + panelH * 0.5f, -1f,
                ACCOUNT_W, panelH, 18f, 18f, 0xF2182A3D, 0xFF41697B, 0xFF091724,
                0.018f, 0.075f, 0f);
        models.addRoundedSlab(closeX + 13f, closeY + 13f, 13f, 26f, 26f, 7f, 13f,
                Colors.lerp(0xFF1A2B3B, 0xFF34788A, hc), 0xFF609EAB, 0xFF0D1B27,
                0f, 0.08f, 0f);
        models.addButtonIcon(Icons.CLOSE, closeX + 13f, closeY + 13f, 18f, 10f,
                hc, false, 0f, 0.08f, 0f);

        int visibleSlot = 0;
        for (int i = 0; i < rows; i++) {
            float y = listTop + i * ROW_H - offset * ROW_H;
            if (y + ROW_H < listTop || y > listTop + accountListH || visibleSlot >= ACCOUNT_ROWS) {
                continue;
            }
            boolean original = i == 0;
            String name = original ? am.originalName() : saved.get(i - 1).name();
            boolean active = original ? am.originalActive() : am.isActive(name);
            boolean over = live && inside(panelX + 8f, y, ACCOUNT_W - 16f, ROW_H - 2f)
                    && mouseY >= listTop && mouseY <= listTop + accountListH;
            float rowHover = accountRowHover(i, dt, over);
            models.addRoundedSlab(panelX + ACCOUNT_W * 0.5f, y + (ROW_H - 4f) * 0.5f,
                    8f, ACCOUNT_W - 18f, ROW_H - 5f, 5f, 10f,
                    Colors.lerp(active ? 0xFF1E5964 : 0xFF1B3042, 0xFF285D6C, rowHover * 0.6f),
                    Colors.lerp(0xFF385568, 0xFF66BDB7, rowHover * 0.5f), 0xFF0D1B29,
                    0f, 0.08f, 0f);
            models.addButtonIcon(Icons.USER, panelX + 27f, y + 17f, 12f, 13f,
                    rowHover, false, 0f, 0.06f, 0f);
            if (active) {
                models.addButtonIcon(Icons.CHECK_CIRCLE, panelX + ACCOUNT_W - 28f, y + 17f,
                        13f, 12f, rowHover, false, 0f, 0.06f, 0f);
            } else if (over && !original) {
                models.addButtonIcon(Icons.DELETE, panelX + ACCOUNT_W - 28f, y + 17f,
                        13f, 11f, rowHover, false, 0f, 0.06f, 0f);
            }
            visibleSlot++;
        }
        if (accountScrollRows > 0) {
            float trackH = accountListH - 7f;
            float knobH = Math.max(16f, trackH * ACCOUNT_ROWS / rows);
            float ky = listTop + 3.5f + (trackH - knobH) * (offset / accountScrollRows);
            models.addRoundedSlab(panelX + ACCOUNT_W - 5f, ky + knobH * 0.5f, 10f,
                    3f, knobH, 4f, 1.5f, 0xFF6DBFC0, 0xFF9AE8DB, 0xFF143541,
                    0f, 0.05f, 0f);
        }
        models.addRoundedSlab(panelX + 8f + fieldW * 0.5f + sx, fieldY + 17f, 8f,
                fieldW, 34f, 6f, 11f, fieldFocused ? 0xFF1D3949 : 0xFF182C3A,
                error != null ? 0xFFDA7D87 : fieldFocused ? 0xFF51BCAE : 0xFF365163,
                0xFF0D1A27, 0f, 0.04f, 0f);
        models.addRoundedSlab(addX + addW * 0.5f, fieldY + 17f, 10f, addW, 34f, 12f, 11f,
                Colors.lerp(0xFF1B5D64, Theme.accent, ha * 0.58f), 0xFF86E9D8, 0xFF103744,
                0f, 0.08f, 0f);
        models.addButtonIcon(Icons.PLAY, addX + 18f, fieldY + 17f, 18f, 12f, ha,
                false, 0f, 0.08f, 0f);
        models.draw(c);

        Shape card = Shape.rect(panelX, panelY, ACCOUNT_W, panelH, 18f);
        c.fill(card, 0x1C07111D);
        c.stroke(card, 1f, 0x5A83D9D0);
        c.textCentered(Fonts.DISPLAY, Lang.t("Accounts"), screenW * 0.5f, panelY + 17f, 18f, INK);
        c.textCentered(Fonts.TEXT, Lang.t("Nickname for servers without a license"), screenW * 0.5f,
                panelY + 38f, 9.5f, INK_FAINT);

        c.pushClip(panelX + 8f, listTop, ACCOUNT_W - 16f, accountListH);
        for (int i = 0; i < rows; i++) {
            float y = listTop + i * ROW_H - offset * ROW_H;
            if (y + ROW_H < listTop || y > listTop + accountListH) {
                continue;
            }
            boolean original = i == 0;
            String name = original ? am.originalName() : saved.get(i - 1).name();
            String label = original ? Lang.t("Launcher account") : lastUsed(saved.get(i - 1).lastUsed());
            float textX = panelX + 43f;
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(name, 11f, ACCOUNT_W - 84f), textX, y + 12f, 11f, INK);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(label, 8.8f, ACCOUNT_W - 84f), textX, y + 25f, 8.8f, INK_FAINT);
            if (live && inside(panelX + 8f, y, ACCOUNT_W - 16f, ROW_H - 2f)
                    && mouseY >= listTop && mouseY <= listTop + accountListH) {
                cursor = StandardCursors.POINTING_HAND;
            }
        }
        c.popClip();

        float textX = panelX + 20f + sx;
        if (field.isEmpty()) {
            c.text(Fonts.TEXT, Lang.t("New nickname"), textX, fieldY + 17f, 10.5f, INK_FAINT);
        }
        c.text(Fonts.TEXT_BOLD, field.toString(), textX, fieldY + 17f, 10.5f, INK);
        if (fieldFocused && caret % 1f < 0.55f) {
            float x = textX + Fonts.TEXT_BOLD.width(field.toString(), 10.5f) + 1f;
            c.rect(x, fieldY + 10f, 1.3f, 14f, 0.6f, Theme.accent);
        }
        c.textCentered(Fonts.TEXT_BOLD, Lang.t("Play"), addX + addW * 0.5f + 3f, fieldY + 17f,
                10.5f, 0xFFF2FFFF);
        if (overAdd) {
            cursor = StandardCursors.POINTING_HAND;
        } else if (live && inside(panelX + 8f, fieldY, fieldW, 34f)) {
            cursor = StandardCursors.IBEAM;
        }
        float noteY = fieldY + 34f + 14f;
        String note = error != null ? error : Lang.t("Takes effect on the next world or server");
        c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(note, 9f, ACCOUNT_W - 28f), screenW * 0.5f, noteY, 9f,
                error == null ? INK_FAINT : ERROR);
    }

    private final Anim[] accountRows = new Anim[64];

    private float accountRowHover(int index, float dt, boolean over) {
        int at = Math.min(index, accountRows.length - 1);
        if (accountRows[at] == null) {
            accountRows[at] = new Anim(0f, 14f);
        }
        return accountRows[at].update(dt, over ? 1f : 0f);
    }

    private static String lastUsed(long when) {
        if (when <= 0L) {
            return Lang.t("Never used");
        }
        long minutes = Math.max(0L, (System.currentTimeMillis() - when) / 60_000L);
        if (minutes < 1L) {
            return Lang.t("Just now");
        }
        if (minutes < 60L) {
            return Lang.f("%s min ago", minutes);
        }
        long hours = minutes / 60L;
        return hours < 24L ? Lang.f("%s h ago", hours) : Lang.f("%s d ago", hours / 24L);
    }

    private boolean inside(float x, float y, float w, float h) {
        return mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;
    }

    private void openAccounts(boolean open) {
        if (accountsOpen == open) {
            return;
        }
        accountsOpen = open;
        fieldFocused = open;
        error = null;
        caret = 0f;
        Sounds.menu(open ? Sfx.OPEN : Sfx.CLOSE);
    }

    private void submitAccount() {
        String name = field.toString().trim();
        if (!AccountManager.validName(name)) {
            error = Lang.t("3 to 16 characters: latin letters, digits and _");
            shake = 1f;
            Sounds.menu(Sfx.SWITCH_OFF);
            return;
        }
        AccountManager.INSTANCE.add(name);
        AccountManager.INSTANCE.login(name);
        field.setLength(0);
        error = null;
        Sounds.menu(Sfx.SWITCH_ON);
    }

    private boolean accountPanelClick(float mx, float my, int button) {
        if (inside(closeX, closeY, 26f, 26f)) {
            openAccounts(false);
            return true;
        }
        AccountManager am = AccountManager.INSTANCE;
        List<AccountManager.Account> saved = am.accounts();
        int rows = saved.size() + 1;
        if (my >= listTop && my <= listTop + accountListH && mx >= panelX + 8f && mx <= panelX + ACCOUNT_W - 8f) {
            int i = (int) Math.floor((my - listTop) / ROW_H + accountScroll.get());
            if (i >= 0 && i < rows) {
                if (i == 0) {
                    am.restoreOriginal();
                    Sounds.menu(Sfx.CLICK);
                } else {
                    String name = saved.get(i - 1).name();
                    if (button == 1 || mx >= panelX + ACCOUNT_W - 43f) {
                        am.remove(name);
                        Sounds.menu(Sfx.SWITCH_OFF);
                        accountScroll.target(Math.min(accountScroll.target(), Math.max(0, rows - 1 - ACCOUNT_ROWS)));
                    } else {
                        am.login(name);
                        Sounds.menu(Sfx.CLICK);
                    }
                }
                fieldFocused = false;
                return true;
            }
        }
        float fieldW = ACCOUNT_W - 100f;
        if (inside(panelX + 8f, fieldY, fieldW, 34f)) {
            fieldFocused = true;
            caret = 0f;
            return true;
        }
        float addX = panelX + 8f + fieldW + 7f;
        if (inside(addX, fieldY, ACCOUNT_W - 16f - fieldW - 7f, 34f)) {
            submitAccount();
            return true;
        }
        fieldFocused = false;
        return inside(panelX, panelY, ACCOUNT_W, panelH);
    }

    // ------------------------------------------------------------------ input

    private boolean introRunning() {
        return fullIntro && age < INTRO_END;
    }

    private void skipIntro() {
        if (introRunning()) {
            age = INTRO_END;
            Sounds.menu(Sfx.TICK);
        }
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        Sounds.userInput();
        float mx = AquaRenderer.fromGuiScaled(click.x());
        float my = AquaRenderer.fromGuiScaled(click.y());
        mouseX = mx;
        mouseY = my;
        int button = click.button();
        if (introRunning()) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (accountPanelClick(mx, my, button)) {
                return true;
            }
            if (!inside(panelX, panelY, ACCOUNT_W, panelH)) {
                openAccounts(false);
            } else {
                return true;
            }
        }
        if (button == 0 && hoveredItem >= 0 && hoveredItem < items.size()) {
            Item item = items.get(hoveredItem);
            if (item.disabled == null) {
                Sounds.menu(Sfx.CLICK);
                item.action.run();
            }
            return true;
        }
        if (button == 0 && hoveredFlower >= 0) {
            float[] f = FLOWERS[hoveredFlower];
            emitNotes(hoveredFlower, screenW * f[0], screenH * f[1]);
            return true;
        }
        if (button == 0 && inside(chipX, chipY, chipW, chipH)) {
            openAccounts(true);
            return true;
        }
        if (button == 0 && inside(creditsX, creditsY - creditsH * 0.5f, creditsW, creditsH)) {
            Sounds.menu(Sfx.CLICK);
            client.setScreen(new CreditsAndAttributionScreen(this));
            return true;
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (accountsOpen && accountScrollRows > 0 && verticalAmount != 0f) {
            float target = accountScroll.target() - (float) Math.signum(verticalAmount);
            accountScroll.target(Math.max(0f, Math.min(accountScrollRows, target)));
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        Sounds.userInput();
        int key = input.key();
        if (introRunning()) {
            skipIntro();
            return true;
        }
        if (accountsOpen) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                if (fieldFocused && field.length() > 0) {
                    field.setLength(0);
                    error = null;
                } else {
                    openAccounts(false);
                }
                return true;
            }
            if (fieldFocused) {
                if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
                    submitAccount();
                } else if (key == GLFW.GLFW_KEY_BACKSPACE) {
                    if (field.length() > 0) {
                        if (input.hasCtrl()) {
                            field.setLength(0);
                        } else {
                            field.setLength(field.length() - 1);
                        }
                    }
                    error = null;
                    caret = 0f;
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_V) {
                    for (char ch : client.keyboard.getClipboard().toCharArray()) {
                        type(ch);
                    }
                } else if (input.hasCtrl() && key == GLFW.GLFW_KEY_A) {
                    field.setLength(0);
                }
                return true;
            }
        }
        ClickGuiModule gui = ModuleManager.get(ClickGuiModule.class);
        if (gui != null && key == gui.bind().key() && key > 0) {
            Sounds.menu(Sfx.OPEN);
            gui.open();
            return true;
        }
        if (!accountsOpen && !items.isEmpty()) {
            if (key == GLFW.GLFW_KEY_DOWN || key == GLFW.GLFW_KEY_TAB && !input.hasShift()) {
                focused = focused < 0 ? 0 : (focused + 1) % items.size();
                Sounds.menu(Sfx.TICK);
                return true;
            }
            if (key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_TAB && input.hasShift()) {
                focused = focused <= 0 ? items.size() - 1 : focused - 1;
                Sounds.menu(Sfx.TICK);
                return true;
            }
            if ((key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE) && focused >= 0) {
                Item item = items.get(focused);
                if (item.disabled == null) {
                    Sounds.menu(Sfx.CLICK);
                    item.action.run();
                }
                return true;
            }
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!accountsOpen || !fieldFocused || !input.isValidChar()) {
            return super.charTyped(input);
        }
        for (char ch : input.asString().toCharArray()) {
            type(ch);
        }
        return true;
    }

    private void type(char ch) {
        if (field.length() >= 16) {
            shake = 0.5f;
            return;
        }
        if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9' || ch == '_') {
            field.append(ch);
            error = null;
            caret = 0f;
        } else if (ch == ' ') {
            field.append('_');
            caret = 0f;
        } else {
            shake = 0.5f;
            error = Lang.t("3 to 16 characters: latin letters, digits and _");
        }
    }

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        focused = -1;
        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public String toString() {
        return "MainMenuScreen[" + String.format(Locale.ROOT, "%.2f", age) + "]";
    }
}
