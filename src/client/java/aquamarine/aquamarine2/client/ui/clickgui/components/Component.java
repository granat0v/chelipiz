package aquamarine.aquamarine2.client.ui.clickgui.components;

/**
 * Pure custom-shader setting row inside a ModuleCard.
 */
public interface Component {

    float height();

    void render(float x, float y, float w, double mx, double my, float alpha);

    boolean mouseClicked(float x, float y, float w, double mx, double my, int button);

    default void mouseDragged(double mx, double my) {}

    default void mouseReleased(double mx, double my, int button) {}

    default boolean keyPressed(int keyCode) { return false; }
}
