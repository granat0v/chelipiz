package zombie.client.replay;

import net.minecraft.client.render.entity.state.EntityRenderState;

import java.util.ArrayList;
import java.util.List;

/**
 * A recorded stretch of the game: one frame per {@code ticksPerFrame} client ticks (20 Hz or 10 Hz for
 * long recordings up to 3 minutes), holding entity render states (live clips), compact disk metadata
 * ({@link ActorMeta}), and the local player's first-person {@link HandState} (items, swings, item use,
 * and totem pop animation) so POV playback shows swords, totems, shields and animations faithfully.
 */
public final class ReplayClip {
    /** Compact disk-serializable metadata for rebuilding an entity when loading a saved {@code .zrep}. */
    public record ActorMeta(String typeId, String name, String uuid, String[] gear) {
    }

    /** First-person hands and action state captured for POV playback. */
    public record HandState(String mainItem, String offItem, float swing, boolean swingOff,
                            boolean using, boolean useOff, float useTicks, int hurt, float totemProgress) {
        public static final HandState EMPTY = new HandState("", "", 0f, false, false, false, 0f, 0, 0f);
    }

    /** One entity in one frame. {@code state} may be null for clips loaded back from disk. */
    public record Actor(int id, EntityRenderState state, double x, double y, double z, boolean self, Pose pose,
                        ActorMeta meta) {
        public Actor(int id, EntityRenderState state, double x, double y, double z, boolean self, Pose pose) {
            this(id, state, x, y, z, self, pose, null);
        }
    }

    /** Real rotation and hit state of a living entity in that tick. */
    public record Pose(float bodyYaw, float headYaw, float pitch, int hurtTime, float swing, float limb, float limbAmp) {
    }

    public record Frame(long tick, List<Actor> actors, double camX, double camY, double camZ, float yaw, float pitch,
                        double selfX, double selfY, double selfZ, HandState hand) {
        public Frame(long tick, List<Actor> actors, double camX, double camY, double camZ, float yaw, float pitch,
                     double selfX, double selfY, double selfZ) {
            this(tick, actors, camX, camY, camZ, yaw, pitch, selfX, selfY, selfZ, HandState.EMPTY);
        }
    }

    final List<Frame> frames;
    final int ticksPerFrame;
    final String worldName;
    final long createdAtMs;

    public ReplayClip(List<Frame> frames) {
        this(frames, 1, "", System.currentTimeMillis());
    }

    public ReplayClip(List<Frame> frames, int ticksPerFrame, String worldName, long createdAtMs) {
        this.frames = new ArrayList<>(frames);
        this.ticksPerFrame = Math.max(1, ticksPerFrame);
        this.worldName = worldName == null ? "" : worldName;
        this.createdAtMs = createdAtMs > 0L ? createdAtMs : System.currentTimeMillis();
    }

    public int size() {
        return frames.size();
    }

    public int ticksPerFrame() {
        return ticksPerFrame;
    }

    public String worldName() {
        return worldName;
    }

    public long createdAtMs() {
        return createdAtMs;
    }

    public List<Frame> frames() {
        return frames;
    }

    public Frame frame(int i) {
        return frames.get(Math.max(0, Math.min(frames.size() - 1, i)));
    }

    public float frameIndex(float timeSeconds) {
        if (frames.size() <= 1) {
            return 0f;
        }
        return Math.max(0f, Math.min(frames.size() - 1, timeSeconds * (20f / ticksPerFrame)));
    }

    public float seconds() {
        return Math.max(0, frames.size() - 1) * (ticksPerFrame / 20f);
    }
}
