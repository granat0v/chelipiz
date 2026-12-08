package aquamarine.aquamarine2.client.replay;

import net.minecraft.client.render.entity.state.EntityRenderState;

import java.util.ArrayList;
import java.util.List;

/**
 * A recorded stretch of the game: one frame per client tick, each with the render states of the entities around
 * (as the game itself would draw them) and where our own camera was.
 */
public final class ReplayClip {
    /** One entity in one frame. */
    public record Actor(int id, EntityRenderState state, double x, double y, double z, boolean self, Pose pose) {
    }

    /**
     * The real rotation and hit state of a living entity in that tick, read from the entity itself: body yaw, head
     * yaw (absolute), pitch, hurt ticks left (10 after a hit), the arm swing and the walk cycle. Playback writes these
     * back into the render state, interpolated, so heads turn and bodies twist exactly as they did.
     */
    public record Pose(float bodyYaw, float headYaw, float pitch, int hurtTime, float swing, float limb, float limbAmp) {
    }

    public record Frame(long tick, List<Actor> actors, double camX, double camY, double camZ, float yaw, float pitch,
                        double selfX, double selfY, double selfZ) {
    }

    final List<Frame> frames;

    public ReplayClip(List<Frame> frames) {
        this.frames = new ArrayList<>(frames);
    }

    public int size() {
        return frames.size();
    }

    public Frame frame(int i) {
        return frames.get(Math.max(0, Math.min(frames.size() - 1, i)));
    }

    /** Length in seconds (20 frames a second). */
    public float seconds() {
        return Math.max(0, frames.size() - 1) / 20f;
    }
}
