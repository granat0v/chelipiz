package zombie.client.ui.pvz;

import zombie.client.account.AccountManager;
import zombie.client.account.SkinFaces;
import zombie.client.fxutil.ColorUtil;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;

/**
 * Dynamic animated Plants vs. Zombies style mascot zombie rendered on the right side of the menus.
 * Features hierarchical skeletal animation with five modes (classic shamble idle, original PvZ disco boogie dance,
 * thriller sway, friendly wave on hover, and startled jump reaction on click), blinking asymmetric bulging eyes
 * whose pupils follow the cursor, lagging red necktie physics, waving hairs, floating dance notes/sparks, and an
 * overhead wooden nameplate displaying the player's active nickname and skin face.
 */
public final class PvzZombieRenderer {
    public enum Dance {
        DISCO("Диско-танец"),
        THRILLER("Триллер"),
        SHAMBLE("Стойка PvZ");

        public final String label;

        Dance(String label) {
            this.label = label;
        }

        public Dance next() {
            Dance[] v = values();
            return v[(ordinal() + 1) % v.length];
        }
    }

    // zombie palette matching the classic Plants vs. Zombies coat zombie
    private static final int OUTLINE = 0xFF151710;
    private static final int SKIN_LIGHT = 0xFFA5B57A;
    private static final int SKIN_MID = 0xFF839660;
    private static final int SKIN_DARK = 0xFF5D6E42;
    private static final int COAT_LIGHT = 0xFF7B573B;
    private static final int COAT_MID = 0xFF5C3E27;
    private static final int COAT_DARK = 0xFF3E2918;
    private static final int PANTS_LIGHT = 0xFF3E5F82;
    private static final int PANTS_DARK = 0xFF28405A;
    private static final int SHIRT = 0xFFDDD8C6;
    private static final int TIE_MAIN = 0xFFC82829;
    private static final int TIE_DARK = 0xFF851617;
    private static final int SHOE = 0xFF2F2622;
    private static final int TOOTH = 0xFFF0E6B4;
    private static final int MOUTH_IN = 0xFF2A1414;

    private Dance dance = Dance.DISCO;
    private boolean autoCycle = true;
    private float cycleTimer;
    private float time;
    private float hover;
    private float jumpTimer = -1f;
    private float namePop;
    private String lastShownName = "";
    private float tieLag;
    private float eyeX;
    private float eyeY;

    // hit bounds updated each frame for hover / click interaction
    private float hitX, hitY, hitW, hitH;

    public Dance dance() {
        return dance;
    }

    public void nextDance() {
        dance = dance.next();
        autoCycle = false;
        cycleTimer = 0f;
        triggerJump();
    }

    public void triggerJump() {
        jumpTimer = 0f;
    }

    public void celebrateAccountSwitch() {
        namePop = 1f;
        jumpTimer = 0f;
    }

    public boolean hitTest(float mx, float my) {
        return PvzTheme.inside(mx, my, hitX, hitY, hitW, hitH);
    }

    public boolean onClick(float mx, float my) {
        if (hitTest(mx, my)) {
            dance = dance.next();
            cycleTimer = 0f;
            triggerJump();
            return true;
        }
        return false;
    }

    /**
     * Renders the animated PvZ zombie anchored at its feet ({@code footX}, {@code footY}) with overall {@code scale}.
     */
    public void render(Canvas c, float footX, float footY, float scale, float mouseX, float mouseY, float dt) {
        time += dt;
        if (autoCycle) {
            cycleTimer += dt;
            if (cycleTimer > 9.5f) {
                cycleTimer = 0f;
                dance = dance.next();
            }
        }
        if (jumpTimer >= 0f) {
            jumpTimer += dt;
            if (jumpTimer > 0.65f) {
                jumpTimer = -1f;
            }
        }
        namePop = Math.max(0f, namePop - dt * 2.6f);

        String activeName = AccountManager.INSTANCE.currentName();
        if (activeName == null || activeName.isEmpty()) {
            activeName = "ZombiePlayer";
        }
        if (!activeName.equals(lastShownName)) {
            if (!lastShownName.isEmpty()) {
                celebrateAccountSwitch();
            }
            lastShownName = activeName;
        }

        // update hit box around the standing zombie
        hitW = 136f * scale;
        hitH = 228f * scale;
        hitX = footX - hitW * 0.5f;
        hitY = footY - hitH;
        boolean hovered = hitTest(mouseX, mouseY);
        hover += ((hovered ? 1f : 0f) - hover) * Math.min(1f, dt * 10f);

        // smooth pupil look-at target toward mouse
        float headRefX = footX;
        float headRefY = footY - 148f * scale;
        float dx = mouseX - headRefX;
        float dy = mouseY - headRefY;
        float dist = (float) Math.sqrt(dx * dx + dy * dy) + 1f;
        float tEyeX = Math.max(-1f, Math.min(1f, dx / Math.max(90f, dist)));
        float tEyeY = Math.max(-1f, Math.min(1f, dy / Math.max(90f, dist)));
        eyeX += (tEyeX - eyeX) * Math.min(1f, dt * 11f);
        eyeY += (tEyeY - eyeY) * Math.min(1f, dt * 11f);

        // compute skeletal animation pose
        float jumpH = 0f;
        float jumpSquash = 0f;
        float jumpWave = 0f;
        if (jumpTimer >= 0f) {
            float p = jumpTimer / 0.65f;
            if (p < 0.72f) {
                float u = p / 0.72f;
                jumpH = (float) Math.sin(u * Math.PI) * 34f;
                jumpWave = (float) Math.sin(u * Math.PI);
            } else {
                float u = (p - 0.72f) / 0.28f;
                jumpSquash = (float) Math.sin(u * Math.PI) * 0.12f;
            }
        }

        float swayX, hipY, torsoTilt, headTilt, jawOpen;
        float lHipA, lKneeA, rHipA, rKneeA;
        float lShA, lElbA, rShA, rElbA;

        switch (dance) {
            case DISCO -> {
                float beat = time * 6.0f;
                float bounce = Math.abs((float) Math.sin(beat));
                float s1 = (float) Math.sin(beat * 0.5f);
                float c1 = (float) Math.cos(beat * 0.5f);
                swayX = s1 * 13f;
                hipY = -bounce * 11f + 3f;
                torsoTilt = s1 * 0.19f;
                headTilt = -s1 * 0.22f + (float) Math.sin(beat) * 0.06f;
                jawOpen = 0.45f + 0.40f * bounce;
                // groovy stepping feet
                lHipA = s1 * 0.34f;
                lKneeA = Math.max(0f, -s1) * 0.42f + bounce * 0.16f;
                rHipA = -s1 * 0.34f;
                rKneeA = Math.max(0f, s1) * 0.42f + bounce * 0.16f;
                // classic PvZ disco arms: one arm pumping high, the other crossing at chest
                lShA = -2.25f + c1 * 0.65f;
                lElbA = -0.55f + (float) Math.sin(beat) * 0.35f;
                rShA = 0.55f + s1 * 0.95f;
                rElbA = -1.25f + c1 * 0.45f;
            }
            case THRILLER -> {
                float beat = time * 4.4f;
                float s1 = (float) Math.sin(beat);
                float s2 = (float) Math.sin(beat * 2f);
                swayX = s1 * 18f;
                hipY = Math.abs(s2) * -6f;
                torsoTilt = s1 * 0.26f;
                headTilt = s1 * 0.30f;
                jawOpen = 0.62f + 0.25f * (float) Math.sin(beat * 2f);
                lHipA = -0.18f + s1 * 0.28f;
                lKneeA = 0.28f + Math.max(0f, s1) * 0.2f;
                rHipA = 0.18f + s1 * 0.22f;
                rKneeA = 0.25f + Math.max(0f, -s1) * 0.24f;
                // iconic zombie claws waving side to side
                lShA = -1.25f + s1 * 0.55f;
                lElbA = -0.85f + s2 * 0.25f;
                rShA = -1.15f + s1 * 0.55f;
                rElbA = -0.95f - s2 * 0.25f;
            }
            default -> {
                float t = time * 2.4f;
                float s1 = (float) Math.sin(t);
                float c1 = (float) Math.cos(t);
                swayX = s1 * 5.5f;
                hipY = (float) Math.abs(s1) * -4.0f;
                torsoTilt = -0.09f + s1 * 0.06f;
                headTilt = 0.11f + c1 * 0.09f;
                jawOpen = 0.22f + 0.16f * (0.5f + 0.5f * (float) Math.sin(t * 0.8f));
                lHipA = -0.12f + s1 * 0.12f;
                lKneeA = 0.14f + Math.max(0f, s1) * 0.12f;
                rHipA = 0.10f - s1 * 0.12f;
                rKneeA = 0.16f + Math.max(0f, -s1) * 0.12f;
                // outstretched shambling arms
                lShA = -1.48f + s1 * 0.14f;
                lElbA = 0.22f + c1 * 0.10f;
                rShA = -1.26f - s1 * 0.16f;
                rElbA = 0.28f - c1 * 0.10f;
            }
        }

        // hover wave blends right arm into a cheerful wave!
        if (hover > 0.01f) {
            float waveA = -2.42f + (float) Math.sin(time * 10.5f) * 0.42f;
            rShA = rShA + (waveA - rShA) * hover;
            rElbA = rElbA + (-0.45f - rElbA) * hover;
            headTilt += -0.12f * hover;
            jawOpen = Math.max(jawOpen, 0.55f * hover);
        }
        // jump flails both arms up
        if (jumpWave > 0.01f) {
            lShA = lShA + (-2.55f - lShA) * jumpWave;
            rShA = rShA + (-2.65f - rShA) * jumpWave;
            lElbA *= (1f - jumpWave * 0.5f);
            rElbA *= (1f - jumpWave * 0.5f);
            jawOpen = Math.max(jawOpen, 0.92f * jumpWave);
        }

        // tie inertia lags behind torso sway
        float targetTie = -torsoTilt * 1.4f - (swayX * 0.025f);
        tieLag += (targetTie - tieLag) * Math.min(1f, dt * 7f);

        // soft feathered ground shadow (shrinks when jumping)
        float shScale = 1f - Math.min(0.45f, jumpH / 80f);
        float shW = 86f * scale * shScale;
        float shH = 16f * scale * shScale;
        c.shadow(Shape.rect(footX - shW * 0.5f + swayX * 0.35f * scale, footY - shH * 0.45f, shW, shH, shH * 0.5f),
                12f * scale, Colors.alpha(0xFF030905, 0.58f), false);

        // soft feathered emerald glow behind the zombie (no harsh circular edge)
        float auraR = (dance == Dance.DISCO ? 64f : 52f) * scale * (0.94f + 0.06f * (float) Math.sin(time * 5.2f));
        float auraAlpha = (dance == Dance.DISCO ? 0.22f : 0.14f) + hover * 0.10f;
        c.shadow(Shape.circle(footX + swayX * 0.5f * scale, footY - 96f * scale, auraR * 0.7f),
                auraR * 0.95f, Colors.alpha(PvzTheme.LIME_GLOW, auraAlpha), false);

        // floating dance notes / lime sparkles during dance modes or hover
        if (dance != Dance.SHAMBLE || hover > 0.1f || jumpTimer >= 0f) {
            drawDanceParticles(c, footX + swayX * 0.5f * scale, footY - 125f * scale, scale, jumpTimer >= 0f);
        }

        // draw zombie hierarchy centered at (footX, footY)
        c.pushTransform(footX, footY, scale * (1f + jumpSquash * 0.6f));
        float bodyScaleY = 1f - jumpSquash;
        c.pushScale(0f, 0f, 1f);
        float px = swayX;
        float py = (-72f + hipY - jumpH) * bodyScaleY;

        // torso top (shoulder line) computed from hip
        float torsoLen = 58f * bodyScaleY;
        float shCenterX = px + (float) Math.sin(torsoTilt) * torsoLen;
        float shCenterY = py - (float) Math.cos(torsoTilt) * torsoLen;
        float perpX = (float) Math.cos(torsoTilt);
        float perpY = (float) Math.sin(torsoTilt);

        // ---- 1. Back leg (right)
        drawLeg(c, px + 11f, py + 4f, rHipA, rKneeA, false);
        // ---- 2. Back arm (left side of body from viewer's perspective, reaching across)
        drawArm(c, shCenterX - perpX * 22f, shCenterY - perpY * 22f + 4f, lShA, lElbA, false);
        // ---- 3. Front leg (left)
        drawLeg(c, px - 10f, py + 4f, lHipA, lKneeA, true);

        // ---- 4. Torso (ragged brown PvZ suit jacket, white shirt V, lapels, dangling red tie)
        drawTorso(c, px, py, shCenterX, shCenterY, perpX, perpY, tieLag);

        // ---- 5. Front arm (right side of viewer)
        drawArm(c, shCenterX + perpX * 22f, shCenterY + perpY * 22f + 5f, rShA, rElbA, true);

        // ---- 6. Neck & iconic oversized PvZ Zombie head
        float neckX = shCenterX + (float) Math.sin(torsoTilt) * 10f;
        float neckY = shCenterY - (float) Math.cos(torsoTilt) * 10f;
        drawCapsule(c, shCenterX, shCenterY - 2f, neckX, neckY - 8f, 9f, SKIN_DARK, OUTLINE, 2.2f);
        float headX = neckX + (float) Math.sin(headTilt) * 14f;
        float headY = neckY - 36f * bodyScaleY;
        drawHead(c, headX, headY, headTilt, jawOpen, eyeX, eyeY, hover > 0.25f || jumpTimer >= 0f);

        c.popTransform();
        c.popTransform();

        // small grass blades planted in front of the shoes
        PvzTheme.drawGrassTuft(c, footX - 28f * scale, footY + 4f * scale, 1.0f * scale);
        PvzTheme.drawGrassTuft(c, footX + 26f * scale, footY + 5f * scale, 0.9f * scale);

        // ---- 7. Overhead wooden nameplate clearly above the zombie's head and wispy hairs
        float plateAnchorY = footY - (244f + jumpH - hipY * 0.35f) * scale;
        drawNameplate(c, footX + swayX * 0.45f * scale, plateAnchorY, scale, activeName, namePop, hover);
    }

    private void drawLeg(Canvas c, float hx, float hy, float hipA, float kneeA, boolean front) {
        float upperLen = 33f;
        float lowerLen = 34f;
        float kx = hx + (float) Math.sin(hipA) * upperLen;
        float ky = hy + (float) Math.cos(hipA) * upperLen;
        float shinA = hipA - kneeA;
        float ax = kx + (float) Math.sin(shinA) * lowerLen;
        float ay = ky + (float) Math.cos(shinA) * lowerLen;
        int col = front ? PANTS_LIGHT : PANTS_DARK;
        drawCapsule(c, hx, hy, kx, ky, 9.2f, col, OUTLINE, 2.4f);
        drawCapsule(c, kx, ky, ax, ay, 8.2f, ColorUtil.lerp(col, PANTS_DARK, 0.25f), OUTLINE, 2.3f);
        // ripped cuff exposing greenish ankle on the front leg
        if (front) {
            c.circle(ax, ay - 2f, 5.2f, SKIN_DARK);
            c.rect(ax - 7f, ay - 9f, 14f, 5.5f, 2f, col);
        }
        // worn leather boot pointing left (towards the menu / house)
        float bx = ax - 9f;
        float by = ay + 1.5f;
        Shape shoe = Shape.rect(bx - 12f, by - 5.5f, 26f, 12.5f, 6f);
        c.fill(shoe.expand(2.1f), OUTLINE);
        c.gradientV(shoe, ColorUtil.lerp(SHOE, 0xFF564840, 0.35f), SHOE);
        c.rect(bx - 9f, by - 3f, 8f, 3.2f, 1.5f, Colors.alpha(0xFFB39F90, 0.25f));
    }

    private void drawArm(Canvas c, float sx, float sy, float shA, float elbA, boolean front) {
        float upper = 29f;
        float lower = 28f;
        // angle 0 = hanging straight down, negative = swinging LEFT toward the menu/viewer
        float ex = sx + (float) Math.sin(shA) * upper;
        float ey = sy + (float) Math.cos(shA) * upper;
        float fa = shA + elbA;
        float wx = ex + (float) Math.sin(fa) * lower;
        float wy = ey + (float) Math.cos(fa) * lower;
        int col = front ? COAT_LIGHT : COAT_DARK;
        drawCapsule(c, sx, sy, ex, ey, 8.0f, col, OUTLINE, 2.3f);
        drawCapsule(c, ex, ey, wx, wy, 7.2f, ColorUtil.lerp(col, COAT_MID, 0.35f), OUTLINE, 2.2f);
        // pale shirt cuff
        c.circle(wx, wy, 5.8f, SHIRT);
        // bony zombie hand with curved fingers
        float hx = wx + (float) Math.sin(fa) * 8f;
        float hy = wy + (float) Math.cos(fa) * 8f;
        drawCapsule(c, wx, wy, hx, hy, 5.8f, front ? SKIN_LIGHT : SKIN_MID, OUTLINE, 1.8f);
        for (int f = -1; f <= 1; f++) {
            float fAng = fa + f * 0.42f;
            float fx = hx + (float) Math.sin(fAng) * 8.5f;
            float fy = hy + (float) Math.cos(fAng) * 8.5f;
            c.line(hx, hy, fx, fy, 4.4f, OUTLINE);
            c.line(hx, hy, fx, fy, 2.6f, front ? SKIN_LIGHT : SKIN_MID);
        }
    }

    private void drawTorso(Canvas c, float hx, float hy, float sx, float sy, float px, float py, float tieLag) {
        // jacket body (chunky capsule + shoulder bar + ragged hem)
        drawCapsule(c, hx, hy + 4f, sx, sy + 5f, 22.5f, COAT_MID, OUTLINE, 2.8f);
        drawCapsule(c, sx - px * 17f, sy + 8f - py * 17f, sx + px * 17f, sy + 8f + py * 17f,
                11.5f, COAT_LIGHT, OUTLINE, 2.4f);

        // inner jacket shadow & ragged hem tufts
        for (int i = -1; i <= 1; i++) {
            float tx = hx + i * 13f;
            c.triangle(tx - 6f, hy + 1f, 12f, 13f, 2.5f, i == 0 ? COAT_DARK : COAT_MID);
        }
        // white shirt chest V
        c.circle(sx, sy + 14f, 11.5f, OUTLINE);
        c.circle(sx, sy + 13.5f, 9.8f, SHIRT);
        // coat lapels
        c.line(sx - 12f, sy + 4f, sx - 2f, sy + 27f, 6.2f, OUTLINE);
        c.line(sx - 12f, sy + 4f, sx - 2f, sy + 27f, 3.6f, COAT_LIGHT);
        c.line(sx + 12f, sy + 4f, sx + 2f, sy + 27f, 6.2f, OUTLINE);
        c.line(sx + 12f, sy + 4f, sx + 2f, sy + 27f, 3.6f, COAT_LIGHT);
        // jacket pocket & button
        c.circle(hx - 11f, hy - 14f, 2.8f, OUTLINE);
        c.circle(hx - 11f, hy - 14f, 1.5f, COAT_DARK);
        c.rect(hx + 4f, hy - 22f, 11f, 3f, 1.2f, Colors.alpha(OUTLINE, 0.5f));

        // dangling red necktie with physics lag!
        float tx0 = sx - 0.5f;
        float ty0 = sy + 9f;
        float tieLen = 33f;
        float tx1 = tx0 + (float) Math.sin(tieLag) * tieLen;
        float ty1 = ty0 + (float) Math.cos(tieLag) * tieLen;
        c.line(tx0, ty0 + 4f, tx1, ty1, 9.5f, OUTLINE);
        c.line(tx0, ty0 + 4f, tx1, ty1, 6.2f, TIE_MAIN);
        c.circle(tx1, ty1 + 2.5f, 5.2f, OUTLINE);
        c.circle(tx1, ty1 + 2.5f, 3.6f, TIE_MAIN);
        c.line(tx0, ty0 + 7f, tx1 - 1f, ty1 - 1f, 1.8f, Colors.alpha(TIE_DARK, 0.65f));
        // tie knot
        c.circle(tx0, ty0 + 2f, 5.8f, OUTLINE);
        c.circle(tx0, ty0 + 2f, 4.1f, TIE_MAIN);
    }

    private void drawHead(Canvas c, float cx, float cy, float tilt, float jawOpen, float lookX, float lookY,
                          boolean excited) {
        float cos = (float) Math.cos(tilt);
        float sin = (float) Math.sin(tilt);
        // helper transform relative to head center
        float jOff = jawOpen * 10f;

        // sparse wispy hairs blowing behind/above the head
        float hairWiggle = (float) Math.sin(time * 5.2f) * 3.5f;
        drawHair(c, cx + sin * 26f - cos * 12f, cy - cos * 26f - sin * 12f, -11f + hairWiggle, -20f, 1.0f);
        drawHair(c, cx + sin * 29f + cos * 3f, cy - cos * 29f + sin * 3f, 2f + hairWiggle * 0.8f, -22f, 1.15f);
        drawHair(c, cx + sin * 24f + cos * 18f, cy - cos * 24f + sin * 18f, 13f + hairWiggle * 0.6f, -16f, 0.9f);

        // big rounded lumpy cranium + darker jaw outline
        float jawCx = cx - sin * (14f + jOff * 0.6f);
        float jawCy = cy + cos * (14f + jOff * 0.6f);
        c.circle(jawCx, jawCy, 25.5f, OUTLINE);
        c.circle(cx, cy - 4f, 31.5f, OUTLINE);
        c.circle(cx - cos * 10f, cy - 2f - sin * 10f, 24f, OUTLINE);

        // main olive skin fill & highlights
        c.circle(jawCx, jawCy, 22.8f, SKIN_DARK);
        c.circle(cx, cy - 4f, 28.8f, SKIN_MID);
        c.circle(cx - cos * 9f, cy - 2f - sin * 9f, 21.5f, SKIN_MID);
        // forehead highlight (bright dome typical of PvZ zombies!)
        c.circle(cx + 2f, cy - 15f, 16.5f, Colors.alpha(SKIN_LIGHT, 0.85f));
        c.circle(cx + 6f, cy - 20f, 7.5f, Colors.alpha(0xFFD6E6A8, 0.48f));
        // cheek bulge shadow on left
        c.circle(cx - 19f, cy + 5f, 9f, Colors.alpha(SKIN_DARK, 0.55f));
        // tiny ear on the right
        c.circle(cx + cos * 28f, cy + sin * 28f - 1f, 7.5f, OUTLINE);
        c.circle(cx + cos * 28f, cy + sin * 28f - 1f, 5.2f, SKIN_DARK);

        // open mouth cavity with square PvZ teeth!
        float mx = jawCx - cos * 6f;
        float my = jawCy + 2f;
        float mw = 28f;
        float mh = 11f + jOff;
        Shape mouth = Shape.rect(mx - mw * 0.5f, my - mh * 0.35f, mw, mh, 6.5f);
        c.fill(mouth.expand(1.8f), OUTLINE);
        c.fill(mouth, MOUTH_IN);
        // top buck teeth (gap in middle!)
        c.rect(mx - 10f, my - mh * 0.32f, 6.5f, 6.5f, 1.4f, TOOTH);
        c.rect(mx - 1.5f, my - mh * 0.32f, 5.5f, 5.2f, 1.4f, TOOTH);
        c.rect(mx + 6f, my - mh * 0.32f, 5.5f, 6.0f, 1.4f, TOOTH);
        // bottom teeth rising with the jaw
        c.rect(mx - 7.5f, my + mh * 0.65f - 6.2f, 5.5f, 5.4f, 1.4f, TOOTH);
        c.rect(mx + 3.5f, my + mh * 0.65f - 5.8f, 6.2f, 5.0f, 1.4f, TOOTH);

        // two crooked nostrils
        c.circle(cx - 12f, cy + 1f, 2.2f, OUTLINE);
        c.circle(cx - 5.5f, cy + 2f, 2.5f, OUTLINE);

        // asymmetric bulging PvZ eyes!
        float blinkCycle = time % 4.6f;
        float blink = (blinkCycle > 4.44f && !excited) ? (float) Math.sin((blinkCycle - 4.44f) / 0.16f * Math.PI) : 0f;
        float rL = excited ? 12.2f : 11.2f;
        float rR = excited ? 9.6f : 8.6f;
        drawEye(c, cx - 15f, cy - 10f, rL, lookX, lookY, blink);
        drawEye(c, cx + 6f, cy - 9f, rR, lookX, lookY, blink);

        // expressive furrowed zombie brow
        float browLift = excited ? -4.2f : 0f;
        c.line(cx - 24f, cy - 22f + browLift, cx - 7f, cy - 20f + browLift * 0.4f, 3.0f, OUTLINE);
        c.line(cx + 0f, cy - 20f + browLift * 0.5f, cx + 16f, cy - 23f + browLift, 2.8f, OUTLINE);
    }

    private void drawEye(Canvas c, float ex, float ey, float r, float lookX, float lookY, float blink) {
        c.circle(ex, ey, r + 2.4f, OUTLINE);
        c.circle(ex, ey, r, 0xFFF7F4E2);
        // subtle socket shadow at top
        c.circle(ex, ey - r * 0.18f, r * 0.92f, Colors.alpha(0xFFB5BC92, 0.25f));
        // iris & tiny pinpoint PvZ pupil looking at cursor
        float px = ex + lookX * (r * 0.42f);
        float py = ey + lookY * (r * 0.36f);
        c.circle(px, py, 2.6f, OUTLINE);
        c.circle(px - 0.8f, py - 0.8f, 0.9f, 0xFFFFFFFF);
        if (blink > 0.05f) {
            float lidH = r * 2.0f * blink;
            c.rect(ex - r, ey - r, r * 2f, lidH, 3f, SKIN_MID);
            c.line(ex - r, ey - r + lidH, ex + r, ey - r + lidH, 2.0f, OUTLINE);
        }
    }

    private void drawHair(Canvas c, float x, float y, float dx, float dy, float s) {
        float mx = x + dx * 0.45f;
        float my = y + dy * 0.65f - 3f * s;
        c.line(x, y, mx, my, 2.2f * s, OUTLINE);
        c.line(mx, my, x + dx, y + dy, 1.5f * s, OUTLINE);
    }

    private void drawCapsule(Canvas c, float x1, float y1, float x2, float y2, float radius, int fill, int outline,
                             float stroke) {
        c.line(x1, y1, x2, y2, (radius + stroke) * 2f, outline);
        c.line(x1, y1, x2, y2, radius * 2f, fill);
    }

    private void drawDanceParticles(Canvas c, float cx, float cy, float scale, boolean burst) {
        int count = burst ? 8 : 4;
        for (int i = 0; i < count; i++) {
            float phase = (time * (burst ? 2.4f : 1.15f) + i * (1f / count)) % 1f;
            float side = (i % 2 == 0) ? -1f : 1f;
            float px = cx + side * (46f + phase * (burst ? 62f : 34f) + (float) Math.sin(time * 3f + i) * 8f) * scale;
            float py = cy - phase * (burst ? 74f : 56f) * scale;
            float alpha = (float) Math.sin(phase * Math.PI);
            int col = (i % 3 == 0) ? PvzTheme.GOLD : PvzTheme.LIME_GLOW;
            c.circle(px, py, 7f * scale * alpha, Colors.alpha(col, 0.22f * alpha));
            c.icon(i % 2 == 0 ? Icons.MUSIC : Icons.SPARKLES, px, py, (11f + 3f * alpha) * scale,
                    Colors.alpha(col, 0.92f * alpha));
        }
    }

    private void drawNameplate(Canvas c, float cx, float cy, float scale, String name, float pop, float hover) {
        float fontS = Math.max(9.0f, 10.2f * scale);
        float faceS = 15f * scale;
        float tw = Fonts.DISPLAY.width(name, fontS);
        float pw = Math.max(92f * scale, faceS + tw + 28f * scale);
        float ph = 24f * scale;
        float popScale = 1f + (float) Math.sin(pop * Math.PI) * 0.16f + hover * 0.04f;

        c.pushScale(cx, cy, popScale);
        // hanging twine lines attaching to zombie aura
        c.line(cx - pw * 0.28f, cy + ph * 0.45f, cx - pw * 0.18f, cy + ph * 0.45f + 12f * scale, 1.4f,
                Colors.alpha(PvzTheme.WOOD_TRIM, 0.65f));
        c.line(cx + pw * 0.28f, cy + ph * 0.45f, cx + pw * 0.18f, cy + ph * 0.45f + 12f * scale, 1.4f,
                Colors.alpha(PvzTheme.WOOD_TRIM, 0.65f));

        Shape board = Shape.rect(cx - pw * 0.5f, cy - ph * 0.5f, pw, ph, 7f * scale);
        c.shadow(board, 10f, Colors.alpha(0xFF000000, 0.55f), true);
        c.fill(board.expand(1.5f), OUTLINE);
        c.gradientV(board, PvzTheme.WOOD_LIGHT, PvzTheme.WOOD_DARK);
        c.stroke(board.expand(-1.6f), 1.1f, Colors.alpha(pop > 0.05f ? PvzTheme.LIME_GLOW : PvzTheme.GOLD, 0.68f));

        // 8x8 skin face of active nickname
        float fx = cx - pw * 0.5f + 6f * scale;
        float fy = cy - faceS * 0.5f;
        Shape faceFrame = Shape.rect(fx - 1f, fy - 1f, faceS + 2f, faceS + 2f, 3.5f);
        c.fill(faceFrame, OUTLINE);
        if (!SkinFaces.draw(c, name, fx, fy, faceS)) {
            c.rect(fx, fy, faceS, faceS, 2.5f, PvzTheme.GRASS_MID);
        }

        // player active nickname
        float tx = fx + faceS + 7f * scale;
        c.text(Fonts.DISPLAY, name, tx + 0.9f, cy + 0.9f, fontS, OUTLINE);
        c.text(Fonts.DISPLAY, name, tx, cy, fontS,
                AccountManager.INSTANCE.originalActive() ? PvzTheme.GOLD : PvzTheme.LIME_GLOW);

        // tiny dance badge pill right underneath the feet
        String tag = hover > 0.3f ? "Нажми: " + dance.next().label : dance.label;
        float pillY = cy - ph * 0.5f - 10f * scale;
        PvzTheme.drawBadge(c, cx, pillY, tag, hover > 0.3f ? PvzTheme.LIME_GLOW : PvzTheme.MUTED_TEXT, false);
        c.popTransform();
    }
}
