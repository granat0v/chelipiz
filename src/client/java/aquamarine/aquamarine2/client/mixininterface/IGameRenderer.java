package aquamarine.aquamarine2.client.mixininterface;

import net.minecraft.client.render.GameRenderer;

/**
 * Duck interface for GameRenderer.
 */
public interface IGameRenderer {
    /**
     * Flushes the vanilla GUI render state, so custom render passes can draw
     * on top of the fully drawn GUI without overlapping it.
     */
    void aq$flushGuiState();
}
