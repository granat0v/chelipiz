package zombie.client.module.impl;

import net.minecraft.client.gui.screen.Screen;
import org.lwjgl.glfw.GLFW;
import zombie.client.module.Category;
import zombie.client.module.Module;
import zombie.client.ui.menu.ClickGuiScreen;

/**
 * The key opener of the ClickGui: its bind (right Shift by default) opens {@link ClickGuiScreen} while
 * no screen is open. The module is not a feature, so it never switches on: it lives on the Interface
 * page of the ClickGui settings as a bind row and never appears as a folder card.
 */
public final class ClickGui extends Module {
    public ClickGui() {
        super("ClickGUI", "Opens the ClickGUI on a key", Category.CLIENT, GLFW.GLFW_KEY_RIGHT_SHIFT);
    }

    @Override
    public void toggle() {
        Screen parent = mc.currentScreen;
        mc.execute(() -> mc.setScreen(new ClickGuiScreen(parent)));
    }

    @Override
    public void setEnabled(boolean value) {
        // never on: the module only holds the opening key
    }

    @Override
    public boolean isEnabled() {
        return false;
    }

    /** The bind is a key press rather than an on/off switch, so it is not saved as a state. */
    @Override
    public boolean isMomentary() {
        return true;
    }

    /** Reached through the Interface page of the ClickGui settings, not through a folder card. */
    @Override
    public boolean isSettingsOnly() {
        return true;
    }
}
