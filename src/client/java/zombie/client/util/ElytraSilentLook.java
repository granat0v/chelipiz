package zombie.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/**
 * Silent elytra course control: the flight follows a chosen look — «the course» — while the
 * camera stays completely free.
 *
 * <p>An elytra's physics steer by the player's own look, and Grim's elytra checks simulate the
 * flight from the look the movement packets carry — so in flight the two can never disagree: a
 * packet look pointing away from the actual flight direction is an impossible state. The only
 * way to fly a chosen course silently is to make the flight itself follow that look: the tick
 * mixin swaps the player's rotation to the course for the duration of the physics tick and puts
 * the real camera back right after — the real camera never moves, the player flies the course,
 * and the movement packets carry the very look the flight obeys. Every piece of the puzzle
 * matches what the server simulates, so there is nothing for Grim's elytra checks to catch.
 */
public final class ElytraSilentLook {

    private static boolean active;
    private static float courseYaw;
    private static float coursePitch;
    private static float savedYaw;
    private static float savedPitch;
    private static boolean swappedThisTick;

    private ElytraSilentLook() {
    }

    /** True while a silent course is steering the flight. */
    public static boolean active() {
        return active;
    }

    /** The course the flight is actually flying right now. */
    public static float courseYaw() {
        return courseYaw;
    }

    public static float coursePitch() {
        return coursePitch;
    }

    /** Starts or updates the silent course — the flight follows this look, the camera stays free. */
    public static void setCourse(float yaw, float pitch) {
        courseYaw = yaw;
        coursePitch = pitch;
        active = true;
    }

    /** Stops the silent course — the flight obeys the camera again from the next tick. */
    public static void release() {
        active = false;
        Rotations.dropAim();
    }

    /**
     * The look for this tick's physics and movement packets: the course itself, unless a strike
     * flick is holding it on the target for this tick (the caller passes that explicitly).
     */
    public static void setCourseLook(float yaw, float pitch) {
        courseYaw = yaw;
        coursePitch = pitch;
    }

    /** Called by the tick mixin at HEAD: swap the rotation to the course before physics runs. */
    public static void beforeTick(ClientPlayerEntity player) {
        swappedThisTick = false;
        if (!active || !player.isGliding()) {
            return;
        }
        savedYaw = player.getYaw();
        savedPitch = player.getPitch();
        player.setYaw(courseYaw);
        player.setPitch(coursePitch);
        swappedThisTick = true;
        // the movement packets must carry the same look the flight obeys — or Grim's elytra
        // simulation sees a lie between the flight and the look
        Rotations.setSilentLook(courseYaw, coursePitch);
    }

    /** Called by the tick mixin at RETURN: put the real camera back after physics and packets. */
    public static void afterTick(ClientPlayerEntity player) {
        if (swappedThisTick) {
            player.setYaw(savedYaw);
            player.setPitch(savedPitch);
            swappedThisTick = false;
        }
    }

    /** Cancels everything (module off) — the flight is handed back to the camera. */
    public static void reset() {
        active = false;
        swappedThisTick = false;
        Rotations.dropAim();
    }

    /** The player's own camera rotation, untouched by any course swap. */
    public static float cameraYaw() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.player != null ? client.player.getYaw() : 0f;
    }
}
