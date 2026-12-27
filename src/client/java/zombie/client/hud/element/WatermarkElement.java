package zombie.client.hud.element;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import zombie.client.discord.DiscordIpc;
import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.module.setting.BoolSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.FadeText;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;

/**
 * The client's watermark: a small glass pill with the logo tile, the wordmark and optional live
 * values (FPS, ping, Discord nickname). It is its own draggable HUD element, independent of the
 * telemetry block and the island.
 */
public final class WatermarkElement extends HudElement implements HudManager.Ticking {
    private static final float H = 23f;
    private static final float PAD_X = 9f;
    private static final float TILE = 15f;
    private static final float GAP = 4.5f;
    private static final float SEG_GAP = 10f;
    private static final float WORD_SIZE = 9f;
    private static final float VALUE_SIZE = 9f;
    private static final float UNIT_SIZE = 7f;

    private final BoolSetting wordmark = add(new BoolSetting("Надпись Zombie", true));
    private final BoolSetting showFps = add(new BoolSetting("Показывать FPS", false));
    private final BoolSetting showPing = add(new BoolSetting("Показывать пинг", false));
    private final BoolSetting showNick = add(new BoolSetting("Показывать ник Discord", false));

    private final Anim boxW = new Anim(90f, 14f);
    private final FadeText fpsFade = new FadeText();
    private final FadeText pingFade = new FadeText();

    private String fpsText = "";
    private String pingText = "";
    private String nickText = "";

    public WatermarkElement() {
        super("watermark", "Watermark", Icons.LOGO, 0f, 0f);
    }

    @Override
    public void tick(MinecraftClient client) {
        // Values are sampled fresh in layout(); nothing to advance here.
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || wordmark.enabled() || showFps.enabled() || showPing.enabled() || showNick.enabled();
    }

    private static int ping(MinecraftClient client) {
        try {
            if (client.player != null && client.getNetworkHandler() != null) {
                PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
                return entry == null ? 0 : entry.getLatency();
            }
        } catch (Throwable ignored) {
        }
        return 0;
    }

    private static String nick(MinecraftClient client) {
        String name = DiscordIpc.discordName();
        if (name != null && !name.isEmpty()) {
            return name;
        }
        try {
            if (client.getSession() != null) {
                return client.getSession().getUsername();
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    @Override
    protected void layout(HudFrame frame) {
        MinecraftClient client = frame.client;
        fpsText = String.valueOf(client.getCurrentFps());
        pingText = String.valueOf(ping(client));
        nickText = nick(client);

        float w = PAD_X * 2f + TILE;
        boolean any = true;
        if (wordmark.enabled()) {
            w += GAP + Fonts.BRAND.width("Zombie", WORD_SIZE);
        }
        if (showFps.enabled()) {
            w += (any ? SEG_GAP : 0f) + Fonts.TEXT_BOLD.width(fpsText, VALUE_SIZE)
                    + 3f + Fonts.TEXT.width("fps", UNIT_SIZE);
            any = true;
        }
        if (showPing.enabled()) {
            w += (any ? SEG_GAP : 0f) + Fonts.TEXT_BOLD.width(pingText, VALUE_SIZE)
                    + 3f + Fonts.TEXT.width("мс", UNIT_SIZE);
            any = true;
        }
        if (showNick.enabled() && !nickText.isEmpty()) {
            w += (any ? SEG_GAP : 0f) + Fonts.NICK.width(nickText, VALUE_SIZE);
            any = true;
        }
        width = boxW.update(frame.dt, Math.max(34f, w));
        height = H;
    }

    private void segment(Canvas c, float x, float midY) {
        c.rect(x, midY - 4.5f, 1f, 9f, 0.5f, Theme.HAIRLINE);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float dt = frame.dt;
        if (atTopEdge()) {
            HudChrome.wave(c, x, y, width, H, topReach(), 0, false);
        } else {
            HudChrome.frame(c, x, y, width, H, 0, false);
        }
        float midY = y + H * 0.5f;
        float px = x + PAD_X;

        Shape tile = Shape.rect(px, midY - TILE * 0.5f, TILE, TILE, 4.5f);
        c.fill(tile, Colors.alpha(Theme.accent, 0.16f));
        c.icon(Icons.LOGO, px + TILE * 0.5f, midY, 10.5f, Theme.accent);
        px += TILE;
        boolean any = true;

        if (wordmark.enabled()) {
            px += GAP;
            c.text(Fonts.BRAND, "Zombie", px, midY + 0.35f, WORD_SIZE, Theme.TEXT);
            px += Fonts.BRAND.width("Zombie", WORD_SIZE);
        }
        if (showFps.enabled()) {
            if (any) {
                segment(c, px + SEG_GAP * 0.5f, midY);
                px += SEG_GAP;
            }
            float vw = Fonts.TEXT_BOLD.width(fpsText, VALUE_SIZE);
            fpsFade.drawRight(c, Fonts.TEXT_BOLD, fpsText, px + vw, midY + 0.1f, VALUE_SIZE, Theme.TEXT, dt);
            px += vw + 3f;
            c.text(Fonts.TEXT, "fps", px, midY + 0.25f, UNIT_SIZE, Colors.alpha(Theme.TEXT_DIM, 0.8f));
            px += Fonts.TEXT.width("fps", UNIT_SIZE);
            any = true;
        }
        if (showPing.enabled()) {
            if (any) {
                segment(c, px + SEG_GAP * 0.5f, midY);
                px += SEG_GAP;
            }
            float vw = Fonts.TEXT_BOLD.width(pingText, VALUE_SIZE);
            pingFade.drawRight(c, Fonts.TEXT_BOLD, pingText, px + vw, midY + 0.1f, VALUE_SIZE, Theme.TEXT, dt);
            px += vw + 3f;
            c.text(Fonts.TEXT, "мс", px, midY + 0.25f, UNIT_SIZE, Colors.alpha(Theme.TEXT_DIM, 0.8f));
            px += Fonts.TEXT.width("мс", UNIT_SIZE);
            any = true;
        }
        if (showNick.enabled() && !nickText.isEmpty()) {
            if (any) {
                segment(c, px + SEG_GAP * 0.5f, midY);
                px += SEG_GAP;
            }
            c.text(Fonts.NICK, nickText, px, midY + 0.15f, VALUE_SIZE, Theme.TEXT_DIM);
        }
    }
}
