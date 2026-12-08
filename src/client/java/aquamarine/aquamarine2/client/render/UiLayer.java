package aquamarine.aquamarine2.client.render;

/** Something drawn by the Aquamarine renderer on top of the vanilla frame. */
public interface UiLayer {
    /**
     * Records the layer into the canvas. Coordinates are logical units of {@link AquaRenderer#uiScale()};
     * mouse coordinates are already converted to the same space.
     */
    void renderUi(Canvas canvas, float mouseX, float mouseY, float deltaSeconds);

    /**
     * Drawn and flushed before {@link #renderUi}, so the glass of the layer blurs it like the world behind
     * (the ClickGui wallpaper). Same coordinates.
     */
    default void renderBackdrop(Canvas canvas, float deltaSeconds) {
    }
}
