package aquamarine.aquamarine2.client.setting;

import aquamarine.aquamarine2.client.util.I18nClient;
import org.lwjgl.glfw.GLFW;

public final class KeybindSetting extends Setting<Integer> {
    public enum BindMode {
        TOGGLE("Перекл.", "Toggle"),
        HOLD("Удерж.", "Hold");

        private final String ru;
        private final String en;

        BindMode(String ru, String en) {
            this.ru = ru;
            this.en = en;
        }

        public String label() {
            return I18nClient.tr(ru, en);
        }
    }

    private BindMode bindMode;
    private final BindMode defaultBindMode;

    public KeybindSetting(String id, String nameRu, String nameEn, int defaultKey, BindMode defaultBindMode) {
        super(id, nameRu, nameEn, defaultKey);
        this.defaultBindMode = defaultBindMode != null ? defaultBindMode : BindMode.TOGGLE;
        this.bindMode = this.defaultBindMode;
    }

    public BindMode bindMode() {
        return bindMode;
    }

    public void setBindMode(BindMode mode) {
        if (mode != null) {
            this.bindMode = mode;
        }
    }

    public void toggleBindMode() {
        this.bindMode = (this.bindMode == BindMode.TOGGLE) ? BindMode.HOLD : BindMode.TOGGLE;
    }

    public void unbind() {
        set(GLFW.GLFW_KEY_UNKNOWN);
    }

    public boolean isBound() {
        int k = get();
        return k != GLFW.GLFW_KEY_UNKNOWN && k != 0 && k != -1;
    }

    @Override
    public void reset() {
        super.reset();
        this.bindMode = defaultBindMode;
    }
}
