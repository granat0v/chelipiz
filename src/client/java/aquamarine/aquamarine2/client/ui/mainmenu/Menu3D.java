package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;

/** Procedural low-poly meshes for the title screen. No image textures or photo assets are used. */
final class Menu3D {
    private static final Scene SCENE = new Scene();

    private Menu3D() {
    }

    static Scene begin(float width, float height, float time) {
        return SCENE.begin(width, height, time);
    }

    static final class Scene {
        private static final int CORNER_STEPS = 4;
        private static final int RING_POINTS = CORNER_STEPS * 4;
        private static final float LIGHT_X = -0.34f;
        private static final float LIGHT_Y = -0.48f;
        private static final float LIGHT_Z = 0.81f;
        private static final float LIGHT_LEN = (float) Math.sqrt(LIGHT_X * LIGHT_X + LIGHT_Y * LIGHT_Y + LIGHT_Z * LIGHT_Z);
        private static final float LIGHT_HX = -0.18f;
        private static final float LIGHT_HY = -0.25f;
        private static final float LIGHT_HZ = 0.95f;
        private static final float LIGHT_HLEN = (float) Math.sqrt(LIGHT_HX * LIGHT_HX + LIGHT_HY * LIGHT_HY + LIGHT_HZ * LIGHT_HZ);
        private static final int[] PETAL_COLORS = {
                0xFF64DCCD, 0xFF76C9F1, 0xFF9BA9FF, 0xFFB7A4FF, 0xFF78E6E0, 0xFF9EDDF1
        };

        private Face[] faces = new Face[1024];
        private int faceCount;
        private float width;
        private float height;
        private float time;
        private float cameraDistance;
        private float focalLength;
        private float meshAlpha = 1f;

        private float centerX;
        private float centerY;
        private float centerZ;
        private float yaw;
        private float pitch;
        private float roll;
        private float cy;
        private float sy;
        private float cp;
        private float sp;
        private float cr;
        private float sr;
        private final float[] points = new float[9];
        private final float[] backRing = new float[RING_POINTS * 2];
        private final float[] wallRing = new float[RING_POINTS * 2];
        private final float[] faceRing = new float[RING_POINTS * 2];
        private final float[] outerGear = new float[32];
        private final float[] innerGear = new float[32];

        private Scene begin(float width, float height, float time) {
            this.width = Math.max(1f, width);
            this.height = Math.max(1f, height);
            this.time = time;
            this.faceCount = 0;
            this.meshAlpha = 1f;
            cameraDistance = Math.max(650f, Math.min(this.width, this.height) * 1.75f);
            focalLength = cameraDistance;
            return this;
        }

        void addRoundedSlab(float x, float y, float z, float w, float h, float depth, float radius,
                            int front, int bevel, int side, float yaw, float pitch, float roll) {
            if (w <= 0f || h <= 0f || depth <= 0f) {
                return;
            }
            setTransform(x, y, z, yaw, pitch, roll);
            float bevelSize = Math.min(Math.min(w, h) * 0.14f, Math.min(3.5f, depth * 0.32f));
            float r = Math.max(0f, Math.min(radius, Math.min(w, h) * 0.5f));
            float innerW = Math.max(1f, w - bevelSize * 2f);
            float innerH = Math.max(1f, h - bevelSize * 2f);
            float innerR = Math.max(0f, Math.min(r - bevelSize * 0.45f, Math.min(innerW, innerH) * 0.5f));
            float backZ = -depth * 0.5f;
            float wallZ = depth * 0.5f - bevelSize;
            float faceZ = depth * 0.5f;
            roundedRing(w, h, r, backRing);
            roundedRing(w, h, r, wallRing);
            roundedRing(innerW, innerH, innerR, faceRing);

            for (int i = 0; i < RING_POINTS; i++) {
                int j = (i + 1) % RING_POINTS;
                float ax = backRing[i * 2], ay = backRing[i * 2 + 1];
                float bx = backRing[j * 2], by = backRing[j * 2 + 1];
                float cx = wallRing[j * 2], cy = wallRing[j * 2 + 1];
                float dx = wallRing[i * 2], dy = wallRing[i * 2 + 1];
                addQuad(ax, ay, backZ, bx, by, backZ, cx, cy, wallZ, dx, dy, wallZ, side);

                ax = wallRing[i * 2];
                ay = wallRing[i * 2 + 1];
                bx = wallRing[j * 2];
                by = wallRing[j * 2 + 1];
                cx = faceRing[j * 2];
                cy = faceRing[j * 2 + 1];
                dx = faceRing[i * 2];
                dy = faceRing[i * 2 + 1];
                int facet = Colors.lerp(bevel, front, 0.18f + 0.12f * (0.5f + 0.5f * (float) Math.sin(i * 1.7f)));
                addQuad(ax, ay, wallZ, bx, by, wallZ, cx, cy, faceZ, dx, dy, faceZ, facet);
                addTriangle(0f, 0f, faceZ, dx, dy, faceZ, cx, cy, faceZ,
                        Colors.lerp(front, 0xFFE9FFFF, 0.035f * (0.5f + 0.5f * (float) Math.sin(i * 0.73f))));
            }
            for (int i = 0; i < RING_POINTS; i++) {
                int j = (i + 1) % RING_POINTS;
                addTriangle(0f, 0f, backZ, backRing[j * 2], backRing[j * 2 + 1], backZ,
                        backRing[i * 2], backRing[i * 2 + 1], backZ, side);
            }
        }

        void addButton(float x, float y, float z, float w, float h, float hover, int icon,
                       boolean disabled, float mouseTiltX, float mouseTiltY, float opacity) {
            float previousAlpha = meshAlpha;
            meshAlpha *= Math.max(0f, Math.min(1f, opacity));
            float tilt = Math.max(0f, Math.min(1f, hover));
            int front = disabled ? 0xFF243247 : Colors.lerp(0xFF17354A, 0xFF1F5867, tilt * 0.72f);
            int bevel = disabled ? 0xFF344156 : Colors.lerp(0xFF2A5B6B, 0xFF72E7DA, 0.18f + tilt * 0.62f);
            int side = disabled ? 0xFF101A29 : Colors.lerp(0xFF0B1A28, 0xFF124456, tilt * 0.45f);
            float yaw = mouseTiltX * (0.045f + tilt * 0.035f) + (float) Math.sin(time * 0.55f + y * 0.03f) * 0.012f;
            float pitch = 0.19f - mouseTiltY * (0.04f + tilt * 0.03f);
            float roll = mouseTiltX * 0.025f;
            addRoundedSlab(x, y + 1.5f, z - 3f, w + 1.5f, h + 1f, 7f, Math.min(14f, h * 0.37f),
                    0xFF081522, 0xFF17293A, 0xFF081522, yaw, pitch, roll);
            addRoundedSlab(x, y, z + tilt * 1.8f, w, h, 13f + tilt * 2f, Math.min(14f, h * 0.37f),
                    front, bevel, side, yaw, pitch, roll);
            if (!disabled && tilt > 0.025f) {
                addRoundedSlab(x, y - h * 0.5f + 3.5f, z + 9f, w * 0.57f, 1.5f + tilt,
                        1.2f, 0.8f, Colors.alpha(0xFFB9FFFF, tilt * 0.78f),
                        Colors.alpha(0xFF73E9E0, tilt * 0.72f), Colors.alpha(0xFF155165, tilt * 0.55f),
                        yaw, pitch, roll);
            }
            addButtonIcon(icon, x - w * 0.5f + 28f, y, z + 10f + tilt * 1.8f,
                    18f, tilt, disabled, yaw, pitch, roll);
            meshAlpha = previousAlpha;
        }

        void addButtonIcon(int icon, float x, float y, float z, float size, float hover,
                           boolean disabled, float yaw, float pitch, float roll) {
            int bright = disabled ? 0xFF718391 : Colors.lerp(0xFF76C9D4, 0xFFB7FFF2, hover * 0.72f);
            int dark = disabled ? 0xFF293A4A : 0xFF1E6875;
            switch (icon) {
                case Icons.CUBE -> addRoundedSlab(x, y, z, size, size, size * 0.72f, 2.5f,
                        bright, Colors.lerp(dark, 0xFF67D9D4, hover * 0.45f), 0xFF183649,
                        yaw + 0.32f, pitch + 0.08f, roll - 0.14f);
                case Icons.SERVER -> {
                    for (int i = 0; i < 3; i++) {
                        float rowY = y + (i - 1) * size * 0.32f;
                        addRoundedSlab(x, rowY, z + (2 - i) * 0.8f, size * 0.96f, size * 0.25f,
                                size * 0.42f, 2.2f, bright, dark, 0xFF102635,
                                yaw + 0.07f, pitch + 0.05f, roll);
                        addGem(x + size * 0.29f, rowY, z + size * 0.25f, size * 0.105f,
                                size * 0.105f, size * 0.09f, 0f, 0f, 0f, 0xFFB6FFF0);
                    }
                }
                case Icons.LAYERS -> {
                    addGem(x - size * 0.2f, y + size * 0.09f, z, size * 0.48f, size * 0.62f,
                            size * 0.35f, 0.18f, -0.12f, -0.16f, bright);
                    addGem(x + size * 0.2f, y - size * 0.08f, z + 2f, size * 0.48f, size * 0.62f,
                            size * 0.35f, -0.2f, 0.12f, 0.14f, 0xFFB7A7FF);
                }
                case Icons.SETTINGS -> addGear(x, y, z, size * 0.48f, size * 0.3f, bright, dark, yaw, pitch, roll);
                case Icons.POWER -> {
                    addGear(x, y, z, size * 0.43f, size * 0.28f, bright, dark, yaw, pitch, roll);
                    addGem(x, y, z + size * 0.18f, size * 0.22f, size * 0.46f,
                            size * 0.16f, 0.12f, -0.1f, 0f, 0xFFD6FFF6);
                }
                case Icons.USER -> {
                    addGem(x, y - size * 0.19f, z, size * 0.36f, size * 0.4f, size * 0.28f,
                            yaw, pitch, roll, bright);
                    addRoundedSlab(x, y + size * 0.21f, z - 0.5f, size * 0.78f, size * 0.4f,
                            size * 0.25f, size * 0.18f, bright, dark, 0xFF102635,
                            yaw, pitch + 0.04f, roll);
                }
                case Icons.CLOSE -> {
                    addRoundedSlab(x, y, z, size * 0.72f, size * 0.17f, size * 0.18f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll + 0.72f);
                    addRoundedSlab(x, y, z + 0.4f, size * 0.72f, size * 0.17f, size * 0.18f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll - 0.72f);
                }
                case Icons.ADD -> {
                    addRoundedSlab(x, y, z, size * 0.7f, size * 0.18f, size * 0.16f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll);
                    addRoundedSlab(x, y, z + 0.3f, size * 0.18f, size * 0.7f, size * 0.16f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll);
                }
                case Icons.PLAY -> addPlayPrism(x, y, z, size, bright, yaw, pitch, roll);
                case Icons.EDIT -> addRoundedSlab(x, y, z, size * 0.84f, size * 0.18f,
                        size * 0.2f, 1f, bright, dark, 0xFF102635, yaw, pitch, roll - 0.68f);
                case Icons.DELETE -> {
                    addRoundedSlab(x, y, z, size * 0.76f, size * 0.17f, size * 0.16f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll + 0.72f);
                    addRoundedSlab(x, y, z + 0.3f, size * 0.76f, size * 0.17f, size * 0.16f, 1f,
                            bright, dark, 0xFF102635, yaw, pitch, roll - 0.72f);
                }
                case Icons.CHECK_CIRCLE -> {
                    addGear(x, y, z, size * 0.44f, size * 0.26f, bright, dark, yaw, pitch, roll);
                    addGem(x, y, z + size * 0.18f, size * 0.22f, size * 0.28f,
                            size * 0.16f, yaw, pitch, roll, 0xFFDCFFF5);
                }
                default -> addGem(x, y, z, size * 0.55f, size * 0.82f, size * 0.38f,
                        yaw, pitch, roll, bright);
            }
        }

        void addFlower(float x, float y, float z, float size, float phase, float hover, float opacity, boolean stem) {
            if (size <= 0.1f || opacity <= 0.001f) {
                return;
            }
            if (stem) {
                int stemColor = Colors.alpha(0xFF48A99E, opacity * 0.9f);
                addRoundedSlab(x, y + size * 1.02f, z - 3f, size * 0.11f, size * 1.75f,
                        size * 0.1f, size * 0.045f, stemColor, Colors.alpha(0xFF7BD8C7, opacity * 0.8f),
                        Colors.alpha(0xFF1D635F, opacity * 0.84f), 0.02f, 0.11f, -0.015f);
                addPetal(x - size * 0.05f, y + size * 0.94f, z + 1f, size * 0.53f, size * 0.19f,
                        size * 0.09f, 2.54f + phase * 0.03f, Colors.alpha(0xFF59C6A7, opacity * 0.82f));
                addPetal(x + size * 0.05f, y + size * 1.22f, z + 1.5f, size * 0.47f, size * 0.18f,
                        size * 0.08f, 0.57f + phase * 0.02f, Colors.alpha(0xFF41A994, opacity * 0.78f));
            }
            float bloom = size * (1f + hover * 0.13f + 0.025f * (float) Math.sin(time * 1.7f + phase));
            for (int i = 0; i < 6; i++) {
                float angle = (float) (i * Math.PI / 3.0 + phase * 0.08f + Math.sin(time * 0.32f + phase) * 0.03f);
                int petal = Colors.alpha(PETAL_COLORS[i], opacity * (0.84f + hover * 0.16f));
                addPetal(x, y, z + (float) Math.sin(angle) * size * 0.035f,
                        bloom * 0.91f, bloom * 0.31f, bloom * 0.16f, angle, petal);
            }
            addGem(x, y, z + bloom * 0.13f, bloom * 0.44f, bloom * 0.51f, bloom * 0.38f,
                    (float) Math.sin(time * 0.22f + phase) * 0.08f, 0.12f, time * 0.045f,
                    Colors.alpha(Colors.lerp(0xFFB8FFF0, 0xFFBCE0FF, 0.5f + 0.5f * (float) Math.sin(time + phase)), opacity));
            if (hover > 0.01f) {
                addOrbit(x, y, z + bloom * 0.16f, bloom * (0.76f + hover * 0.12f),
                        Math.max(0.65f, size * 0.022f), phase + time * 0.12f, 0.34f, 0.16f,
                        Colors.alpha(0xFFB8FFF4, hover * opacity * 0.75f));
            }
        }

        void addGem(float x, float y, float z, float w, float h, float d,
                    float yaw, float pitch, float roll, int color) {
            if (w <= 0f || h <= 0f || d <= 0f) {
                return;
            }
            setTransform(x, y, z, yaw, pitch, roll);
            int n = 8;
            for (int i = 0; i < n; i++) {
                float a0 = (float) (i * Math.PI * 2.0 / n);
                float a1 = (float) ((i + 1) * Math.PI * 2.0 / n);
                float x0 = (float) Math.cos(a0) * w * 0.5f;
                float z0 = (float) Math.sin(a0) * d * 0.5f;
                float x1 = (float) Math.cos(a1) * w * 0.5f;
                float z1 = (float) Math.sin(a1) * d * 0.5f;
                int facet = Colors.lerp(color, (i % 2 == 0 ? 0xFFE5FFFF : 0xFF518BBD), i % 2 == 0 ? 0.19f : 0.12f);
                addTriangle(0f, -h * 0.5f, 0f, x0, 0f, z0, x1, 0f, z1, facet);
                addTriangle(0f, h * 0.5f, 0f, x1, 0f, z1, x0, 0f, z0,
                        Colors.lerp(facet, 0xFF0E3B59, 0.18f));
            }
        }

        void addOrbit(float x, float y, float z, float radius, float tube, float phase,
                      float pitch, float roll, int color) {
            if (radius <= 0f || tube <= 0f) {
                return;
            }
            setTransform(x, y, z, 0.08f, pitch, roll + phase * 0.08f);
            int around = 24;
            int sides = 5;
            for (int i = 0; i < around; i++) {
                float a0 = (float) (i * Math.PI * 2.0 / around + phase);
                float a1 = (float) ((i + 1) * Math.PI * 2.0 / around + phase);
                for (int j = 0; j < sides; j++) {
                    float b0 = (float) (j * Math.PI * 2.0 / sides);
                    float b1 = (float) ((j + 1) * Math.PI * 2.0 / sides);
                    float r0 = radius + tube * (float) Math.cos(b0);
                    float r1 = radius + tube * (float) Math.cos(b1);
                    float ax = r0 * (float) Math.cos(a0), ay = r0 * (float) Math.sin(a0), az = tube * (float) Math.sin(b0);
                    float bx = r0 * (float) Math.cos(a1), by = r0 * (float) Math.sin(a1), bz = tube * (float) Math.sin(b0);
                    float cx = r1 * (float) Math.cos(a1), cy = r1 * (float) Math.sin(a1), cz = tube * (float) Math.sin(b1);
                    float dx = r1 * (float) Math.cos(a0), dy = r1 * (float) Math.sin(a0), dz = tube * (float) Math.sin(b1);
                    addQuad(ax, ay, az, bx, by, bz, cx, cy, cz, dx, dy, dz,
                            Colors.lerp(color, 0xFFE6FFFF, 0.12f + 0.10f * (float) Math.sin(i * 0.35f + j)));
                }
            }
        }

        private void addPetal(float x, float y, float z, float length, float width, float depth,
                              float angle, int color) {
            setTransform(x, y, z, 0f, 0f, angle);
            float tipX = length;
            float shoulderX = length * 0.54f;
            float ridgeX = length * 0.5f;
            float front = depth * 0.5f;
            int light = Colors.lerp(color, 0xFFE8FFFF, 0.24f);
            int mid = Colors.lerp(color, 0xFF6ECBCF, 0.15f);
            int dark = Colors.lerp(color, 0xFF123B58, 0.42f);
            // The petal is a beveled, double-sided solid, not a billboard or a texture.
            float backRidge = -depth * 0.5f;
            addTriangle(0f, 0f, 0f, shoulderX, -width, 0f, ridgeX, 0f, front, mid);
            addTriangle(shoulderX, -width, 0f, tipX, 0f, 0f, ridgeX, 0f, front, light);
            addTriangle(tipX, 0f, 0f, shoulderX, width, 0f, ridgeX, 0f, front, mid);
            addTriangle(shoulderX, width, 0f, 0f, 0f, 0f, ridgeX, 0f, front, light);
            addTriangle(0f, 0f, 0f, ridgeX, 0f, backRidge, shoulderX, -width, 0f, dark);
            addTriangle(shoulderX, -width, 0f, ridgeX, 0f, backRidge, tipX, 0f, 0f, dark);
            addTriangle(tipX, 0f, 0f, ridgeX, 0f, backRidge, shoulderX, width, 0f, dark);
            addTriangle(shoulderX, width, 0f, ridgeX, 0f, backRidge, 0f, 0f, 0f, dark);
        }

        private void addGear(float x, float y, float z, float radius, float depth, int front, int side,
                             float yaw, float pitch, float roll) {
            setTransform(x, y, z, yaw, pitch, roll);
            int points = 16;
            float innerR = radius * 0.46f;
            float frontZ = depth * 0.5f;
            float backZ = -depth * 0.5f;
            for (int i = 0; i < points; i++) {
                float a = (float) (i * Math.PI * 2.0 / points);
                float outerR = radius * (i % 2 == 0 ? 1f : 0.78f);
                outerGear[i * 2] = (float) Math.cos(a) * outerR;
                outerGear[i * 2 + 1] = (float) Math.sin(a) * outerR;
                innerGear[i * 2] = (float) Math.cos(a) * innerR;
                innerGear[i * 2 + 1] = (float) Math.sin(a) * innerR;
            }
            for (int i = 0; i < points; i++) {
                int j = (i + 1) % points;
                float ox0 = outerGear[i * 2], oy0 = outerGear[i * 2 + 1];
                float ox1 = outerGear[j * 2], oy1 = outerGear[j * 2 + 1];
                float ix0 = innerGear[i * 2], iy0 = innerGear[i * 2 + 1];
                float ix1 = innerGear[j * 2], iy1 = innerGear[j * 2 + 1];
                int face = Colors.lerp(front, 0xFFD9FFFF, i % 4 == 0 ? 0.22f : 0.04f);
                addQuad(ix0, iy0, frontZ, ox0, oy0, frontZ, ox1, oy1, frontZ, ix1, iy1, frontZ, face);
                addQuad(ox0, oy0, backZ, ox1, oy1, backZ, ox1, oy1, frontZ, ox0, oy0, frontZ, side);
                addQuad(ix1, iy1, backZ, ix0, iy0, backZ, ix0, iy0, frontZ, ix1, iy1, frontZ, side);
            }
            addGem(x, y, z + depth * 0.48f, radius * 0.38f, radius * 0.38f, depth * 0.45f,
                    0.12f, 0.1f, 0f, 0xFFC5FFF4);
        }

        private void addPlayPrism(float x, float y, float z, float size, int color,
                                 float yaw, float pitch, float roll) {
            setTransform(x, y, z, yaw, pitch, roll);
            float left = -size * 0.35f;
            float top = -size * 0.48f;
            float bottom = size * 0.48f;
            float tip = size * 0.48f;
            float front = size * 0.18f;
            float back = -front;
            int side = Colors.lerp(color, 0xFF123D50, 0.42f);
            // A solid triangular prism, rather than a flat play glyph.
            addTriangle(left, top, front, tip, 0f, front, left, bottom, front, color);
            addTriangle(left, top, back, left, bottom, back, tip, 0f, back, side);
            addQuad(left, top, back, left, top, front, tip, 0f, front, tip, 0f, back, side);
            addQuad(tip, 0f, back, tip, 0f, front, left, bottom, front, left, bottom, back, side);
            addQuad(left, bottom, back, left, bottom, front, left, top, front, left, top, back, side);
        }

        private void roundedRing(float w, float h, float radius, float[] out) {
            float r = Math.max(0f, Math.min(radius, Math.min(w, h) * 0.5f));
            int index = 0;
            for (int corner = 0; corner < 4; corner++) {
                float cx = switch (corner) {
                    case 0, 3 -> -w * 0.5f + r;
                    default -> w * 0.5f - r;
                };
                float cy = switch (corner) {
                    case 0, 1 -> -h * 0.5f + r;
                    default -> h * 0.5f - r;
                };
                float start = switch (corner) {
                    case 0 -> (float) Math.PI;
                    case 1 -> (float) (-Math.PI * 0.5);
                    case 2 -> 0f;
                    default -> (float) (Math.PI * 0.5);
                };
                for (int step = 0; step < CORNER_STEPS; step++) {
                    float a = start + (float) (Math.PI * 0.5) * step / CORNER_STEPS;
                    out[index++] = cx + (float) Math.cos(a) * r;
                    out[index++] = cy + (float) Math.sin(a) * r;
                }
            }
        }

        private void setTransform(float x, float y, float z, float yaw, float pitch, float roll) {
            centerX = x;
            centerY = y;
            centerZ = z;
            this.yaw = yaw;
            this.pitch = pitch;
            this.roll = roll;
            cy = (float) Math.cos(yaw);
            sy = (float) Math.sin(yaw);
            cp = (float) Math.cos(pitch);
            sp = (float) Math.sin(pitch);
            cr = (float) Math.cos(roll);
            sr = (float) Math.sin(roll);
        }

        private void addQuad(float ax, float ay, float az, float bx, float by, float bz,
                             float cx, float cy, float cz, float dx, float dy, float dz, int color) {
            addTriangle(ax, ay, az, bx, by, bz, cx, cy, cz, color);
            addTriangle(ax, ay, az, cx, cy, cz, dx, dy, dz, color);
        }

        private void addTriangle(float ax, float ay, float az, float bx, float by, float bz,
                                 float cx, float cy, float cz, int baseColor) {
            transformPoint(ax, ay, az, 0);
            transformPoint(bx, by, bz, 3);
            transformPoint(cx, cy, cz, 6);
            float wx0 = points[0], wy0 = points[1], wz0 = points[2];
            float wx1 = points[3], wy1 = points[4], wz1 = points[5];
            float wx2 = points[6], wy2 = points[7], wz2 = points[8];
            float ux = wx1 - wx0, uy = wy1 - wy0, uz = wz1 - wz0;
            float vx = wx2 - wx0, vy = wy2 - wy0, vz = wz2 - wz0;
            float nx = uy * vz - uz * vy;
            float ny = uz * vx - ux * vz;
            float nz = ux * vy - uy * vx;
            float nlen = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
            if (nlen < 1.0e-5f) {
                return;
            }
            nx /= nlen;
            ny /= nlen;
            nz /= nlen;
            float diffuse = Math.max(0f, (nx * LIGHT_X + ny * LIGHT_Y + nz * LIGHT_Z) / LIGHT_LEN);
            float specDot = Math.max(0f, (nx * LIGHT_HX + ny * LIGHT_HY + nz * LIGHT_HZ) / LIGHT_HLEN);
            float specular = (float) Math.pow(specDot, 16.0) * 0.17f;
            int color = Colors.alpha(shade(baseColor, 0.37f + diffuse * 0.64f, specular), meshAlpha);

            float scale0 = focalLength / Math.max(48f, cameraDistance - wz0);
            float scale1 = focalLength / Math.max(48f, cameraDistance - wz1);
            float scale2 = focalLength / Math.max(48f, cameraDistance - wz2);
            float sx0 = width * 0.5f + (wx0 - width * 0.5f) * scale0;
            float sy0 = height * 0.5f + (wy0 - height * 0.5f) * scale0;
            float sx1 = width * 0.5f + (wx1 - width * 0.5f) * scale1;
            float sy1 = height * 0.5f + (wy1 - height * 0.5f) * scale1;
            float sx2 = width * 0.5f + (wx2 - width * 0.5f) * scale2;
            float sy2 = height * 0.5f + (wy2 - height * 0.5f) * scale2;
            float depth = (wz0 + wz1 + wz2) / 3f;
            addProjected(sx0, sy0, sx1, sy1, sx2, sy2, depth, color);
        }

        private void transformPoint(float x, float y, float z, int at) {
            float rx = x * cr - y * sr;
            float ry = x * sr + y * cr;
            float py = ry * cp - z * sp;
            float pz = ry * sp + z * cp;
            float px = rx * cy + pz * sy;
            float pzz = -rx * sy + pz * cy;
            points[at] = centerX + px;
            points[at + 1] = centerY + py;
            points[at + 2] = centerZ + pzz;
        }

        private void addProjected(float x0, float y0, float x1, float y1, float x2, float y2,
                                  float depth, int color) {
            if (faceCount == faces.length) {
                Face[] bigger = new Face[faces.length * 2];
                System.arraycopy(faces, 0, bigger, 0, faces.length);
                faces = bigger;
            }
            Face face = faces[faceCount];
            if (face == null) {
                face = new Face();
                faces[faceCount] = face;
            }
            faceCount++;
            face.set(x0, y0, x1, y1, x2, y2, depth, color);
        }

        private void sort(int low, int high) {
            int i = low;
            int j = high;
            float pivot = faces[(low + high) >>> 1].depth;
            while (i <= j) {
                while (faces[i].depth < pivot) {
                    i++;
                }
                while (faces[j].depth > pivot) {
                    j--;
                }
                if (i <= j) {
                    Face swap = faces[i];
                    faces[i] = faces[j];
                    faces[j] = swap;
                    i++;
                    j--;
                }
            }
            if (low < j) {
                sort(low, j);
            }
            if (i < high) {
                sort(i, high);
            }
        }

        void draw(Canvas canvas) {
            if (faceCount == 0) {
                return;
            }
            if (faceCount > 1) {
                sort(0, faceCount - 1);
            }
            for (int i = 0; i < faceCount; i++) {
                Face face = faces[i];
                canvas.meshTriangle(face.x0, face.y0, face.x1, face.y1, face.x2, face.y2, face.color);
            }
        }

        private static int shade(int color, float brightness, float specular) {
            float a = ((color >>> 24) & 0xFF) / 255f;
            float r = ((color >> 16) & 0xFF) / 255f;
            float g = ((color >> 8) & 0xFF) / 255f;
            float b = (color & 0xFF) / 255f;
            r = Math.min(1f, r * brightness + specular);
            g = Math.min(1f, g * brightness + specular);
            b = Math.min(1f, b * brightness + specular);
            return (Math.round(a * 255f) << 24) | (Math.round(r * 255f) << 16)
                    | (Math.round(g * 255f) << 8) | Math.round(b * 255f);
        }

        private static final class Face {
            float x0, y0, x1, y1, x2, y2, depth;
            int color;

            void set(float x0, float y0, float x1, float y1, float x2, float y2, float depth, int color) {
                this.x0 = x0;
                this.y0 = y0;
                this.x1 = x1;
                this.y1 = y1;
                this.x2 = x2;
                this.y2 = y2;
                this.depth = depth;
                this.color = color;
            }
        }
    }
}
