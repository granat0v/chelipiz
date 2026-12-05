package aquamarine.aquamarine2.client.hud;

import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.render.SpriteAtlas;
import aquamarine.aquamarine2.client.setting.Setting;
import aquamarine.aquamarine2.client.theme.ClientTheme;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.I18nClient;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Base class for draggable, proportionally anchored, individually scalable HUD widgets.
 */
public abstract class HudWidget {
    protected static final MinecraftClient mc = MinecraftClient.getInstance();

    private final String id;
    private final String nameRu;
    private final String nameEn;
    private final String descRu;
    private final String descEn;
    private final SpriteAtlas.Icon icon;

    private boolean enabled;
    private boolean expanded = false;

    // Normalized anchor coordinates [0..1] across screen so resizing the window preserves edge/corner alignment
    private final float defaultAnchorX;
    private final float defaultAnchorY;
    private float anchorX;
    private float anchorY;
    private float scale = 1.0f;

    // Last rendered unscaled dimensions (updated each render)
    protected float width = 100.0f;
    protected float height = 26.0f;

    // UI animation states
    public float toggleAnim = 0.0f;
    public float expandAnim = 0.0f;

    private final List<Setting<?>> settings = new ArrayList<>();

    protected HudWidget(
            String id,
            String nameRu, String nameEn,
            String descRu, String descEn,
            SpriteAtlas.Icon icon,
            float defaultAnchorX, float defaultAnchorY,
            boolean defaultEnabled
    ) {
        this.id = id;
        this.nameRu = nameRu;
        this.nameEn = nameEn;
        this.descRu = descRu;
        this.descEn = descEn;
        this.icon = icon;
        this.defaultAnchorX = defaultAnchorX;
        this.defaultAnchorY = defaultAnchorY;
        this.anchorX = defaultAnchorX;
        this.anchorY = defaultAnchorY;
        this.enabled = defaultEnabled;
        this.toggleAnim = defaultEnabled ? 1.0f : 0.0f;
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

    public String description() {
        return I18nClient.tr(descRu, descEn);
    }

    public SpriteAtlas.Icon icon() {
        return icon;
    }

    public List<Setting<?>> settings() {
        return Collections.unmodifiableList(settings);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void toggle() {
        this.enabled = !this.enabled;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public void toggleExpanded() {
        this.expanded = !this.expanded;
    }

    public float anchorX() {
        return anchorX;
    }

    public float anchorY() {
        return anchorY;
    }

    public void setAnchor(float ax, float ay) {
        this.anchorX = Anim.clamp(ax, 0.0f, 1.0f);
        this.anchorY = Anim.clamp(ay, 0.0f, 1.0f);
    }

    public float scale() {
        return scale;
    }

    public void setScale(float s) {
        this.scale = Anim.clamp(s, 0.70f, 1.50f);
    }

    public float scaledWidth() {
        return width * scale;
    }

    public float scaledHeight() {
        return height * scale;
    }

    public float screenX(float screenW) {
        float freeW = Math.max(0.0f, screenW - scaledWidth());
        return freeW * anchorX;
    }

    public float screenY(float screenH) {
        float freeH = Math.max(0.0f, screenH - scaledHeight());
        return freeH * anchorY;
    }

    public void setScreenPosition(float px, float py, float screenW, float screenH) {
        float freeW = Math.max(1.0f, screenW - scaledWidth());
        float freeH = Math.max(1.0f, screenH - scaledHeight());
        this.anchorX = Anim.clamp(px / freeW, 0.0f, 1.0f);
        this.anchorY = Anim.clamp(py / freeH, 0.0f, 1.0f);
    }

    public void resetPositionAndSettings() {
        this.anchorX = defaultAnchorX;
        this.anchorY = defaultAnchorY;
        this.scale = 1.0f;
        for (Setting<?> s : settings) {
            s.reset();
        }
    }

    public abstract void render(
            RenderEngine r,
            float x, float y,
            ClientTheme theme,
            VisualStyleSettings style,
            float dt,
            boolean editorPreview
    );
}
