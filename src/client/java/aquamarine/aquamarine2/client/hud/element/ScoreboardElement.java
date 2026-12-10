package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudStyle;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.StyledText;
import aquamarine.aquamarine2.client.ui.Colors;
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
    private final Anim gap = new Anim(0f, 12f);
    private static final float PIECE = 15f;
    private static final float TITLE_PIECE = 25f;
    /** Corners along the cuts of the semi-split view. */
    private static final float CUT = 3f;
    private static final float INNER_PAD = 2f;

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
        views(true, VIEW_FULL);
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
        boolean head = headerOn();
        float w = head ? title.width(view() == View.FULL ? 9.5f : 11f) : 0f;
        for (Line line : lines) {
            float scoreW = !scores.enabled() || line.score.isBlank() ? 0f : line.score.width(SIZE) + 12f;
            w = Math.max(w, line.name.width(SIZE) + scoreW);
        }
        float g = gap.update(frame.dt, switch (view()) {
            case FULL -> 0f;
            case SEMI -> HudStyle.GAP_SEMI;
            case SPLIT -> HudStyle.GAP_SPLIT;
        });
        float in = inset();
        float tw = Math.max(110f, w + PAD * 2f);
        float th = view() == View.FULL
                ? (head ? HEADER + INNER_PAD : PAD - 2f) + lines.size() * ROW + (head ? INNER_PAD + HudStyle.INSET : PAD - 2f)
                : in * 2f + (head ? titleH() + g : 0f) + lines.size() * PIECE + Math.max(0, lines.size() - 1) * g;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = panelW.update(frame.dt, tw);
        height = panelH.update(frame.dt, th);
    }

    /** Inset of the inner pieces of the semi-split body. */
    private float inset() {
        return view() == View.SEMI ? HudStyle.INSET : 0f;
    }

    /** Height of the title: on the semi-split body it stays on the card, a split title is a card of its own. */
    private float titleH() {
        return view() == View.SEMI ? HEADER - 1f : TITLE_PIECE;
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        boolean head = headerOn();
        boolean full = view() == View.FULL;
        float g = gap.get();
        float in = inset();
        float titleH = full ? HEADER : titleH();
        float rowH = full ? ROW : PIECE;
        float firstRow = full ? y + (head ? HEADER + INNER_PAD : PAD - 2f) : y + in + (head ? titleH + g : 0f);
        if (full) {
            HudStyle.card(c, Shape.rect(x, y, width, height, HudStyle.R_CARD));
            if (head && !lines.isEmpty()) {
                HudStyle.inner(c, Shape.rect(x + HudStyle.INSET, y + HEADER, width - HudStyle.INSET * 2f,
                        height - HEADER - HudStyle.INSET, HudStyle.R_INNER));
            }
        } else {
            drawPieces(c, x, y, head, firstRow, rowH, g, in);
        }
        c.pushClip(x, y, width, height);
        if (head) {
            float ts = full ? 9.5f : view() == View.SEMI ? 10f : 11f;
            float tw = title.width(ts);
            float tx = centered.enabled() ? x + (width - tw) * 0.5f : x + PAD;
            title.draw(c, tx, y + in + titleH * 0.5f + (full ? 0.5f : 0f), ts, Theme.TEXT);
        }
        float right = x + width - PAD;
        for (int i = 0; i < lines.size(); i++) {
            Line line = lines.get(i);
            float cy = firstRow + rowH * 0.5f + i * (rowH + (full ? 0f : g));
            line.name.draw(c, x + PAD, cy, SIZE, Theme.TEXT);
            if (!scores.enabled() || line.score.isBlank()) {
                continue;
            }
            if (isNumber(line.plainScore) && scoreColor.is("Приглушённый")) {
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

    /** Semi-split: one card holding a lighter piece per line. Split: separate cards, the title the largest. */
    private void drawPieces(Canvas c, float x, float y, boolean head, float firstRow, float rowH, float g, float in) {
        boolean semi = view() == View.SEMI;
        if (semi) {
            HudStyle.card(c, Shape.rect(x, y, width, height, HudStyle.R_CARD));
            for (int i = 0; i < lines.size(); i++) {
                boolean first = i == 0 && !head;
                boolean last = i == lines.size() - 1;
                float top = first ? HudStyle.R_INNER : CUT + 1f;
                float bottom = last ? HudStyle.R_INNER : CUT + 1f;
                HudStyle.inner(c, Shape.rect(x + in, firstRow + i * (rowH + g), width - in * 2f, rowH)
                        .radii(top, top, bottom, bottom));
            }
            return;
        }
        if (head) {
            HudStyle.card(c, Shape.rect(x, y, width, TITLE_PIECE, HudStyle.R_PIECE + 1f));
        }
        for (int i = 0; i < lines.size(); i++) {
            HudStyle.card(c, Shape.rect(x, firstRow + i * (rowH + g), width, rowH, HudStyle.R_PIECE));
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
