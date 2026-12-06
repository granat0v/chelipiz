package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.StyledText;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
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
 * Sidebar objective drawn by the client. Uses the same data as vanilla (team color slot, hidden
 * entries, number formats, team prefixes) and keeps the server's colors, but on a blurred panel with
 * the client's type. Plain numeric scores roll on odometers.
 */
public final class ScoreboardElement extends HudElement {
    private static final Comparator<ScoreboardEntry> ORDER = Comparator.comparing(ScoreboardEntry::value).reversed()
            .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);
    private static final float ROW = 12.5f;
    private static final float PAD = 9f;
    private static final float HEADER = 22f;
    private static final float SIZE = 8.5f;

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<String, Odometer> odometers = new HashMap<>();
    private final List<Line> lines = new ArrayList<>();
    private StyledText title = StyledText.EMPTY;

    private record Line(String owner, StyledText name, StyledText score, String plainScore) {
    }

    public ScoreboardElement() {
        super("scoreboard", "Scoreboard", Icons.TROPHY, 1f, 0.5f);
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
                title = StyledText.plain("Aquamarine", Theme.TEXT);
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
        float w = title.width(9.5f);
        for (Line line : lines) {
            float scoreW = line.score.isBlank() ? 0f : line.score.width(SIZE) + 12f;
            w = Math.max(w, line.name.width(SIZE) + scoreW);
        }
        float tw = Math.max(110f, w + PAD * 2f);
        float th = HEADER + lines.size() * ROW + PAD - 2f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = panelW.update(frame.dt, tw);
        height = panelH.update(frame.dt, th);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        frame.panel(c, Shape.rect(x, y, width, height, 11f));
        c.pushClip(x, y, width, height);
        float tw = title.width(9.5f);
        title.draw(c, x + (width - tw) * 0.5f, y + HEADER * 0.5f + 1f, 9.5f, Theme.TEXT);
        c.rect(x + PAD, y + HEADER, width - PAD * 2f, 1f, 0f, Theme.HAIRLINE);
        float right = x + width - PAD;
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            float cy = y + HEADER + 4f + ROW * 0.5f + i * ROW;
            line.name.draw(c, x + PAD, cy, SIZE, Theme.TEXT);
            if (line.score.isBlank()) {
                continue;
            }
            if (isNumber(line.plainScore)) {
                // vanilla's red score numbers read as errors here, numbers use the dim text tone
                odometers.computeIfAbsent(line.owner, k -> new Odometer())
                        .draw(c, Fonts.TEXT_BOLD, line.plainScore, right, cy, SIZE, Theme.TEXT_DIM, frame.dt);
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
