package aquamarine.aquamarine2.client.module;

import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import aquamarine.aquamarine2.client.setting.Setting;
import aquamarine.aquamarine2.client.util.I18nClient;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();

    private final String id;
    private final String nameRu;
    private final String nameEn;
    private final String descRu;
    private final String descEn;
    private final Category category;

    private boolean enabled;
    private boolean favorite;
    private boolean showInArrayList = true;
    private boolean expanded = false;

    // UI smooth animation states
    public float toggleAnim = 0.0f;
    public float expandAnim = 0.0f;
    public float hoverAnim = 0.0f;
    public float arraySlideAnim = 0.0f;

    private final KeybindSetting keybind;
    private final List<Setting<?>> settings = new ArrayList<>();

    protected Module(
            String id,
            String nameRu, String nameEn,
            String descRu, String descEn,
            Category category
    ) {
        this(id, nameRu, nameEn, descRu, descEn, category, GLFW.GLFW_KEY_UNKNOWN, KeybindSetting.BindMode.TOGGLE);
    }

    protected Module(
            String id,
            String nameRu, String nameEn,
            String descRu, String descEn,
            Category category,
            int defaultKey,
            KeybindSetting.BindMode bindMode
    ) {
        this.id = id;
        this.nameRu = nameRu;
        this.nameEn = nameEn;
        this.descRu = descRu;
        this.descEn = descEn;
        this.category = category;
        this.keybind = new KeybindSetting("keybind", "Клавиша", "Keybind", defaultKey, bindMode);
    }

    protected <T extends Setting<?>> T addSetting(T setting) {
        settings.add(setting);
        return setting;
    }

    public String id() {
        return id;
    }

    public String name() {
        return I18nClient.tr(nameRu, nameEn);
    }

    public String nameRu() {
        return nameRu;
    }

    public String nameEn() {
        return nameEn;
    }

    public String description() {
        return I18nClient.tr(descRu, descEn);
    }

    public String hudSuffix() {
        return "";
    }

    public Category category() {
        return category;
    }

    public KeybindSetting keybind() {
        return keybind;
    }

    public List<Setting<?>> settings() {
        return Collections.unmodifiableList(settings);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean state) {
        setEnabledSilent(state, true);
    }

    public void setEnabledSilent(boolean state, boolean notify) {
        if (this.enabled == state) {
            return;
        }
        this.enabled = state;
        if (state) {
            onEnable();
        } else {
            onDisable();
        }
        if (notify && mc != null && mc.world != null) {
            NotificationManager.INSTANCE.pushModuleToggle(this, state);
        }
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public boolean isFavorite() {
        return favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public void toggleFavorite() {
        this.favorite = !this.favorite;
    }

    public boolean isShownInArrayList() {
        return showInArrayList;
    }

    public void setShownInArrayList(boolean show) {
        this.showInArrayList = show;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }

    public void toggleExpanded() {
        this.expanded = !this.expanded;
    }

    public void resetDefaults() {
        for (Setting<?> s : settings) {
            s.reset();
        }
        keybind.reset();
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    public void onTick() {
    }

    public void onRenderFrame(float deltaSeconds) {
    }
}
