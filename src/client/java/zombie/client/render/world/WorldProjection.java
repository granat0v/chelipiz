package zombie.client.render.world;

import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

/**
 * The camera of the last rendered world frame, captured at the start of {@code WorldRenderer.render}, so the UI can
 * place things over world positions (name tags, item tags).
 */
public final class WorldProjection {
    private static final Matrix4f VIEW = new Matrix4f();
    private static final Matrix4f PROJECTION = new Matrix4f();
    private static final Matrix4f INV_VIEW_CACHED = new Matrix4f();
    private static final Matrix4f INV_PROJ_CACHED = new Matrix4f();
    private static boolean invDirty = true;
    private static final Vector4f POINT = new Vector4f();
    private static double camX;
    private static double camY;
    private static double camZ;
    private static float tickDelta = 1f;
    private static boolean ready;
    private static int frames;

    private WorldProjection() {
    }

    public static void capture(Camera camera, Matrix4f view, Matrix4f projection) {
        VIEW.set(view);
        PROJECTION.set(projection);
        Vec3d pos = camera.getCameraPos();
        camX = pos.x;
        camY = pos.y;
        camZ = pos.z;
        tickDelta = camera.getLastTickProgress();
        ready = true;
        frames++;
        invDirty = true;
    }

    private static final float[] FOG = {0.6f, 0.7f, 0.9f};

    /** Fog (horizon) colour of the frame, used as the sky in wet reflections. */
    public static void captureFog(Vector4f fog) {
        if (fog != null) {
            FOG[0] = fog.x;
            FOG[1] = fog.y;
            FOG[2] = fog.z;
        }
    }

    public static float[] fog() {
        return FOG;
    }

    /** Camera rotation of the frame (world, camera-relative → view). Do not modify. */
    public static Matrix4f view() {
        return VIEW;
    }

    /** World projection of the frame (includes view bobbing). Do not modify. */
    public static Matrix4f projection() {
        return PROJECTION;
    }

    /** Cached inverse view matrix for this frame (computed once per capture, shared by every pass). Do not modify. */
    public static Matrix4f viewInverse() {
        if (invDirty) {
            INV_VIEW_CACHED.set(VIEW).invert();
            INV_PROJ_CACHED.set(PROJECTION).invert();
            invDirty = false;
        }
        return INV_VIEW_CACHED;
    }

    /** Cached inverse projection matrix for this frame. Do not modify. */
    public static Matrix4f projectionInverse() {
        viewInverse();
        return INV_PROJ_CACHED;
    }

    public static boolean isReady() {
        return ready;
    }

    public static void reset() {
        ready = false;
        frames = 0;
        invDirty = true;
    }

    /** True once 60 world frames have rendered since joining: chunk streaming and UBO growth settled. */
    public static boolean settled() {
        return frames > 60;
    }

    /** Partial tick the world was rendered with (for interpolating entity positions). */
    public static float tickDelta() {
        return tickDelta;
    }

    public static double cameraX() {
        return camX;
    }

    public static double cameraY() {
        return camY;
    }

    public static double cameraZ() {
        return camZ;
    }

    /**
     * Projects a world position to normalised device coordinates.
     *
     * @param out receives x and y in -1..1 (y up) and the view depth
     * @return false when the point is behind the camera
     */
    public static boolean project(double x, double y, double z, float[] out) {
        if (!ready) {
            return false;
        }
        POINT.set((float) (x - camX), (float) (y - camY), (float) (z - camZ), 1f);
        VIEW.transform(POINT);
        PROJECTION.transform(POINT);
        if (POINT.w <= 0.05f) {
            return false;
        }
        out[0] = POINT.x / POINT.w;
        out[1] = POINT.y / POINT.w;
        out[2] = POINT.w;
        return true;
    }
}
