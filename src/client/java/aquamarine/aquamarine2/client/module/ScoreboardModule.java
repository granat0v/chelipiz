package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.HudElement;
import aquamarine.aquamarine2.client.api.settings.BooleanSetting;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Custom shader-rendered Scoreboard sidebar replacing vanilla's blocky sidebar.
 */
public final class ScoreboardModule extends HudElement {

    private static final Comparator<ScoreboardEntry> ENTRY_COMPARATOR = Comparator
            .comparingInt(ScoreboardEntry::value)
            .reversed()
            .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);

    public final BooleanSetting showNumbers = new BooleanSetting("Show Scores", false);
    public final BooleanSetting hideVanilla = new BooleanSetting("Replace Vanilla", true);

    private record Row(String text, String score) {}
    private String objectiveTitle = "";
    private final List<Row> rows = new ArrayList<>();

    public ScoreboardModule() {
        super("Scoreboard", Anchor.BOTTOM_RIGHT, "Styled glass scoreboard with toned header and neon wave border");
        addSetting(showNumbers);
        addSetting(hideVanilla);
        enabled = true;
    }

    @Override
    public void measure() {
        rows.clear();
        objectiveTitle = "";

        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null) {
            width = 0f;
            height = 0f;
            return;
        }

        Scoreboard sb = mc.world.getScoreboard();
        ScoreboardObjective obj = sb.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (obj == null) {
            width = 0f;
            height = 0f;
            return;
        }

        objectiveTitle = stripCodes(obj.getDisplayName().getString());
        if (objectiveTitle.isBlank()) objectiveTitle = "Scoreboard";

        List<ScoreboardEntry> entries = sb.getScoreboardEntries(obj).stream()
                .filter(e -> !e.hidden())
                .sorted(ENTRY_COMPARATOR)
                .limit(15)
                .toList();

        for (ScoreboardEntry e : entries) {
            Team team = sb.getScoreHolderTeam(e.owner());
            Text formatted = Team.decorateName(team, e.name());
            String lineText = stripCodes(formatted.getString());
            rows.add(new Row(lineText, Integer.toString(e.value())));
        }

        if (rows.isEmpty()) {
            width = 0f;
            height = 0f;
            return;
        }

        ThemeSettings ts = Aquamarine.get().themes().settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float maxW = p.width(objectiveTitle, 0.94f * fs) + 24f;
        for (Row r : rows) {
            float rw = p.width(r.text, 0.90f * fs) + 18f;
            if (showNumbers.get()) {
                rw += s.width(r.score, 0.88f * fs) + 10f;
            }
            if (rw > maxW) maxW = rw;
        }

        float headerH = 20f * fs;
        float lineH = p.height(0.90f * fs) + 3.2f;
        this.width = (float) Math.ceil(Math.max(112f, maxW));
        this.height = (float) Math.ceil(headerH + 10f + rows.size() * lineH);
    }

    @Override
    public void renderHud(float alpha) {
        if (rows.isEmpty() || width <= 1f || height <= 1f) return;

        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();
        FontRenderer s = Aquamarine.get().fonts().secondary();
        float fs = ts.fontScale;

        float headerH = 20f * fs;
        Renderer.panelChrome(x, y, width, height, ts.cornerRadius, headerH, alpha, ts.hudBlur, 0.80f);

        p.drawCentered(objectiveTitle, x + width * 0.5f,
                       y + (headerH - p.height(0.94f * fs)) * 0.5f,
                       0.94f * fs, Color.mulAlpha(tm.accent(), alpha));

        float lineH = p.height(0.90f * fs) + 3.2f;
        float cy = y + headerH + 5.5f;
        for (Row r : rows) {
            p.draw(r.text, x + 9f, cy, 0.90f * fs, Color.mulAlpha(t.text, alpha));
            if (showNumbers.get()) {
                float sw = s.width(r.score, 0.88f * fs);
                s.draw(r.score, x + width - 9f - sw, cy, 0.88f * fs, Color.mulAlpha(tm.accent2(), alpha));
            }
            cy += lineH;
        }
    }

    private static String stripCodes(String in) {
        if (in == null || in.isEmpty()) return "";
        StringBuilder out = new StringBuilder(in.length());
        for (int i = 0; i < in.length(); i++) {
            char c = in.charAt(i);
            if (c == '\u00A7' && i + 1 < in.length()) {
                i++;
                continue;
            }
            out.append(c);
        }
        return out.toString();
    }
}
