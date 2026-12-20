package zombie.client.hud.element;

import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudStyle;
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
 * Sidebar objective on a single airy Liquid Glass card with the signature accent notch,
 * fading hairline header divider and tabular odometer score values.
 */
public final class ScoreboardElement extends HudElement {
    private static final Comparator<ScoreboardEntry> ORDER = Comparator.comparing(ScoreboardEntry::value).reversed()
            .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);
    private static final float ROW = 13f;
    private static final float PAD = 9.5f;
    private static final float HEADER = 21f;
    private static final float SIZE = 8.5f;

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);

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
        float w = head ? title.width(9f) + 12f : 0f;
        for (Line line : lines) {
            float scoreW = !scores.enabled() || line.score.isBlank() ? 0f : line.score.width(SIZE) + 14f;
            w = Math.max(w, line.name.width(SIZE) + scoreW);
        }
        float tw = Math.max(114f, w + PAD * 2f);
        float th = (head ? HEADER + 5f : 7f) + lines.size() * ROW + 7f;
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
        HudStyle.card(c, Shape.rect(x, y, width, height, HudStyle.R_CARD));
        c.pushClip(x, y, width, height);
        float firstRow = y + (head ? HEADER + 5f : 7f);
        if (head) {
            float ts = 9f;
            float tw = title.width(ts);
            float cy = y + HEADER * 0.5f + 0.5f;
            HudStyle.notch(c, x + 5f, cy, 8f, Theme.accent, 0.9f);
            float tx = centered.enabled() ? x + (width - tw) * 0.5f : x + PAD + 3f;
            title.draw(c, tx, cy, ts, Theme.TEXT);
            if (!lines.isEmpty()) {
                HudStyle.divider(c, x + PAD, y + HEADER, width - PAD * 2f, 0.9f);
            }
        }
        float right = x + width - PAD;
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            float cy = firstRow + ROW * 0.5f + i * ROW;
            line.name.draw(c, x + PAD, cy, SIZE, Theme.TEXT);
            if (!scores.enabled() || line.score.isBlank()) {
                continue;
            }
            if (isNumber(line.plainScore) && scoreColor.is("Приглушённый")) {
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
