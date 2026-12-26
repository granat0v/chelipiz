package zombie.client.util;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/**
 * The attack ray, checked the way the server checks it. Grim rewinds the position history and
 * validates every attack by casting from the eye along the rotation the click was judged against
 * — if that ray does not pass through the target's hitbox, the attack is impossible and gets
 * flagged. Vanilla never sends such an attack (its own crosshair ray has to hit first), so a
 * client that attacks without a true ray-box intersection is detected instantly. Every hit this
 * client fires is gated on this test.
 */
public final class CombatRay {

    private CombatRay() {
    }

    /** The look direction (unit vector) for Minecraft yaw/pitch in degrees. */
    public static Vec3d lookDir(float yaw, float pitch) {
        double yr = Math.toRadians(yaw);
        double pr = Math.toRadians(pitch);
        double cosPitch = Math.cos(pr);
        return new Vec3d(-Math.sin(yr) * cosPitch, -Math.sin(pr), Math.cos(yr) * cosPitch);
    }

    /**
     * True when the ray from the eye along (yaw, pitch) passes through the box inflated by
     * {@code expand} — the same 0.1 inflation vanilla's own crosshair raycast uses.
     */
    public static boolean hitsBox(Vec3d eye, float yaw, float pitch, Box box, double expand) {
        double dirX = lookDirX(yaw, pitch);
        double dirY = lookDirY(pitch);
        double dirZ = lookDirZ(yaw, pitch);
        double minX = box.minX - expand;
        double minY = box.minY - expand;
        double minZ = box.minZ - expand;
        double maxX = box.maxX + expand;
        double maxY = box.maxY + expand;
        double maxZ = box.maxZ + expand;
        return hitsSlab(eye.x, eye.y, eye.z, dirX, dirY, dirZ, minX, minY, minZ, maxX, maxY, maxZ);
    }

    /**
     * Like {@link #hitsBox} but additionally the intersection must lie within {@code maxDist}
     * blocks of the eye — the reach gate: a ray through the box at 4 blocks is still an
     * impossible hit under a 3.0-capped profile, and the server's rewind measures the same
     * closest-point distance.
     */
    public static boolean hitsBoxWithin(Vec3d eye, float yaw, float pitch, Box box, double expand, double maxDist) {
        double t = rayEntryDistance(eye, yaw, pitch, box, expand);
        return t >= 0.0 && t <= maxDist;
    }

    /** Distance from the eye to the closest point of the box (0 when the eye is inside), blocks. */
    public static double distanceToBox(Vec3d eye, Box box) {
        double dx = Math.max(0.0, Math.max(box.minX - eye.x, eye.x - box.maxX));
        double dy = Math.max(0.0, Math.max(box.minY - eye.y, eye.y - box.maxY));
        double dz = Math.max(0.0, Math.max(box.minZ - eye.z, eye.z - box.maxZ));
        return Math.sqrt(dx * dx + dy * dy + dz * dz);
    }

    /** Entry distance of the (yaw, pitch) ray into the expanded box, or -1 when it misses. */
    public static double rayEntryDistance(Vec3d eye, float yaw, float pitch, Box box, double expand) {
        double dx = lookDirX(yaw, pitch);
        double dy = lookDirY(pitch);
        double dz = lookDirZ(yaw, pitch);
        double[] slab = slabEntry(eye.x, eye.y, eye.z, dx, dy, dz,
                box.minX - expand, box.minY - expand, box.minZ - expand,
                box.maxX + expand, box.maxY + expand, box.maxZ + expand);
        return slab == null ? -1.0 : slab[0];
    }

    /**
     * Slab test returning {entryDistance, exitDistance} or null on a miss. Note the entry can be
     * 0 when the eye starts inside the expanded box (tMin starts at 0) — that matches vanilla's
     * own crosshair behaviour for point-blank targets.
     */
    private static double[] slabEntry(double ox, double oy, double oz, double dx, double dy, double dz,
                                      double minX, double minY, double minZ,
                                      double maxX, double maxY, double maxZ) {
        double tMin = 0.0;
        double tMax = Double.MAX_VALUE;
        if (Math.abs(dx) < 1.0e-9) {
            if (ox < minX || ox > maxX) return null;
        } else {
            double t1 = (minX - ox) / dx;
            double t2 = (maxX - ox) / dx;
            if (t1 > t2) { double t = t1; t1 = t2; t2 = t; }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) return null;
        }
        if (Math.abs(dy) < 1.0e-9) {
            if (oy < minY || oy > maxY) return null;
        } else {
            double t1 = (minY - oy) / dy;
            double t2 = (maxY - oy) / dy;
            if (t1 > t2) { double t = t1; t1 = t2; t2 = t; }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) return null;
        }
        if (Math.abs(dz) < 1.0e-9) {
            if (oz < minZ || oz > maxZ) return null;
        } else {
            double t1 = (minZ - oz) / dz;
            double t2 = (maxZ - oz) / dz;
            if (t1 > t2) { double t = t1; t1 = t2; t2 = t; }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) return null;
        }
        return tMax >= 0.0 ? new double[]{tMin, tMax} : null;
    }

    private static double lookDirX(float yaw, float pitch) {
        return -Math.sin(Math.toRadians(yaw)) * Math.cos(Math.toRadians(pitch));
    }

    private static double lookDirY(float pitch) {
        return -Math.sin(Math.toRadians(pitch));
    }

    private static double lookDirZ(float yaw, float pitch) {
        return Math.cos(Math.toRadians(yaw)) * Math.cos(Math.toRadians(pitch));
    }

    /** Slab-method ray/AABB intersection for a unit direction from the eye. */
    private static boolean hitsSlab(double ox, double oy, double oz, double dx, double dy, double dz,
                                    double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        double tMin = 0.0;
        double tMax = Double.MAX_VALUE;
        // X slab
        if (Math.abs(dx) < 1.0e-9) {
            if (ox < minX || ox > maxX) {
                return false;
            }
        } else {
            double t1 = (minX - ox) / dx;
            double t2 = (maxX - ox) / dx;
            if (t1 > t2) {
                double t = t1;
                t1 = t2;
                t2 = t;
            }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) {
                return false;
            }
        }
        // Y slab
        if (Math.abs(dy) < 1.0e-9) {
            if (oy < minY || oy > maxY) {
                return false;
            }
        } else {
            double t1 = (minY - oy) / dy;
            double t2 = (maxY - oy) / dy;
            if (t1 > t2) {
                double t = t1;
                t1 = t2;
                t2 = t;
            }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) {
                return false;
            }
        }
        // Z slab
        if (Math.abs(dz) < 1.0e-9) {
            if (oz < minZ || oz > maxZ) {
                return false;
            }
        } else {
            double t1 = (minZ - oz) / dz;
            double t2 = (maxZ - oz) / dz;
            if (t1 > t2) {
                double t = t1;
                t1 = t2;
                t2 = t;
            }
            tMin = Math.max(tMin, t1);
            tMax = Math.min(tMax, t2);
            if (tMin > tMax) {
                return false;
            }
        }
        return tMax >= 0.0;
    }

    /** Angular distance in degrees between two looks, per axis — cheap pre-filter. */
    public static double lookError(float yawA, float pitchA, float yawB, float pitchB) {
        double dy = Math.abs(MathHelper.wrapDegrees(yawA - yawB));
        double dp = Math.abs(pitchA - pitchB);
        return Math.max(dy, dp);
    }

    /**
     * LineOfSightPlace: the ray from the eye along the look THIS tick's movement packet carries
     * must actually hit the clicked block on the clicked face. Grim raytraces every placement
     * from the position of the following movement packet — a click whose ray misses the face is
     * an impossible placement and gets flagged instantly. Every block click in this client passes
     * this test first.
     */
    public static boolean placementRayHits(net.minecraft.client.MinecraftClient client,
                                           net.minecraft.client.network.ClientPlayerEntity player,
                                           net.minecraft.util.math.BlockPos block,
                                           Vec3d clickPoint, net.minecraft.util.math.Direction face) {
        float[] look = Rotations.lookThisTick();
        Vec3d eye = player.getEyePos();
        Vec3d lookPoint = eye.add(lookDir(look[0], look[1]).multiply(eye.distanceTo(clickPoint) + 0.5));
        var hit = client.world.raycast(new net.minecraft.world.RaycastContext(eye, lookPoint,
                net.minecraft.world.RaycastContext.ShapeType.COLLIDER,
                net.minecraft.world.RaycastContext.FluidHandling.ANY, player));
        return hit.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK
                && hit.getBlockPos().equals(block) && hit.getSide() == face;
    }
}
