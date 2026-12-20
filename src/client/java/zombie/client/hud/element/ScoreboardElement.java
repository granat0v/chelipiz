package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Odometer;
import zombie.client.ui.StyledText;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Sidebar objective rendered from scratch as a crisp faceted leaderboard table:
 * tinted header band with a sharp accent rule underneath, alternating subtle zebra bands
 * and tabular odometer scores.
 */
public final class ScoreboardElement extends HudElement {
    private static final Comparator<ScoreboardEntry> ORDER = Comparator.comparing(ScoreboardEntry::value).reversed()
            .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);
    private static final float ROW = 14f;
    private static final float PAD = 8f;
    private static final float HEADER = 19f;
    private static final float SIZE = 8.4f;

    private final Anim panelW = new Anim(-1f, 14f);
    private final Anim panelH = new Anim(-1f, 14f);

    private final BoolSetting scores = add(new BoolSetting("Очки", true));
    private final ModeSetting scoreColor = add(new ModeSetting("Цвет очков", "Приглушённый", "Приглушённый", "Как на сервере"));
    private final BoolSetting centered = add(new BoolSetting("Заголовок по центру", true));
    private final Map<String, Odometer> odometers = new HashMap<>();
    private final List<Line> lines = new ArrayList<>();
    private StyledText title = StyledText.EMPTY;

    private record Line(String owner, StyledText name, StyledText score, String plainScore) {
    }

    public ScoreboardElement() {
        super("scoreboard", "Scoreboard", Icons.TROPHY, 1f, 0.5f);
        headerSetting(true);
    }

    private ScoreboardObjective objective(HudFrame frame) {
        if (frame.client.world == null || frame.player == null) {
            return null;
        }
        Scoreboard scoreboard = frame.client.world.getScoreboard();
        Team team = scoreboard.getScoreHolderTeam(frame.player.getNameForScoreboard());
        if (team != null) {
            ScoreboardDisplaySlot slot = ScoreboardDisplaySlot.fromFormatting(team.getColor());
            if (slot != null) {
                ScoreboardObjective teamObjective = scoreboard.getObjectiveForSlot(slot);
                if (teamObjective != null) {
                    return teamObjective;
                }
            }
        }
        return scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return objective(frame) != null;
    }

    private void collect(HudFrame frame) {
        lines.clear();
        ScoreboardObjective objective = objective(frame);
        if (objective == null) {
            if (frame.editing) {
                title = StyledText.plain("Zombie", Theme.TEXT);
                String[][] sample = {{"Режим", "Дуэли"}, {"Убийства", "12"}, {"Смерти", "3"}, {"Онлайн", "248"}};
                for (String[] row : sample) {
                    lines.add(new Line(row[0], StyledText.plain(row[0], Theme.TEXT_DIM), StyledText.plain(row[1], Theme.TEXT), row[1]));
                }
            }
            return;
        }
        Scoreboard scoreboard = objective.getScoreboard();
        NumberFormat format = objective.getNumberFormatOr(StyledNumberFormat.RED);
        title = StyledText.of(objective.getDisplayName());
        List<ScoreboardEntry> entries = new ArrayList<>();
        for (ScoreboardEntry entry : scoreboard.getScoreboardEntries(objective)) {
            if (!entry.hidden()) {
                entries.add(entry);
            }
        }
        entries.sort(ORDER);
        int count = Math.min(15, entries.size());
        for (int i = 0; i < count; i++) {
            ScoreboardEntry entry = entries.get(i);
            Team team = scoreboard.getScoreHolderTeam(entry.owner());
            Text name = Team.decorateName(team, entry.name());
            Text score = entry.formatted(format);
            StyledText scoreText = StyledText.of(score);
            lines.add(new Line(entry.owner(), StyledText.of(name), scoreText, scoreText.plain()));
        }
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        boolean head = headerOn();
        float w = head ? title.width(9f) + 16f : 0f;
        for (Line line : lines) {
            float scoreW = !scores.enabled() || line.score.isBlank() ? 0f : line.score.width(SIZE) + 16f;
            w = Math.max(w, line.name.width(SIZE) + scoreW);
        }
        float tw = Math.max(114f, w + PAD * 2f);
        float th = (head ? HEADER : 2f) + lines.size() * ROW + 2f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = panelW.update(frame.dt, tw);
        height = panelH.update(frame.dt, th);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean head = headerOn();
        HudChrome.frame(c, x, y, width, height, 0, true);
        c.pushClip(x, y, width, height);
        float firstRow = y + (head ? HEADER + 1f : 2f);
        if (head) {
            c.rect(x + 0.5f, y + 0.5f, width - 1f, HEADER - 0.5f, 0f, Theme.DARK ? 0x1AFFFFFF : 0x14000000);
            float ts = 8.8f;
            float tw = title.width(ts);
            float cy = y + HEADER * 0.5f;
            float tx = centered.enabled() ? x + (width - tw) * 0.5f : x + PAD;
            title.draw(c, tx, cy, ts, Theme.TEXT);
            c.gradientH(Shape.rect(x + 1f, y + HEADER - 1f, width - 2f, 1f, 0f), Theme.accent, Theme.ACCENT_2);
        }
        float right = x + width - PAD;
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            float ry = firstRow + i * ROW;
            if ((i & 1) == 1) {
                c.rect(x + 1f, ry, width - 2f, ROW, 0f, Theme.DARK ? 0x0CFFFFFF : 0x0A000000);
            }
            float cy = ry + ROW * 0.5f;
            line.name.draw(c, x + PAD, cy, SIZE, Theme.TEXT);
            if (!scores.enabled() || line.score.isBlank()) {
                continue;
            }
            if (isNumber(line.plainScore) && scoreColor.is("Приглушённый")) {
                odometers.computeIfAbsent(line.owner, k -> new Odometer())
                        .draw(c, Fonts.TEXT_BOLD, line.plainScore, right, cy, SIZE, Theme.accent, frame.dt);
            } else {
                line.score.draw(c, right - line.score.width(SIZE), cy, SIZE, Theme.TEXT);
            }
        }
        c.popClip();
        if (odometers.size() > 64) {
            odometers.clear();
        }
    }

    private static boolean isNumber(String s) {
        if (s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!(ch >= '0' && ch <= '9') && !(i == 0 && ch == '-')) {
                return false;
            }
        }
        return true;
    }
}
