package zombie.client.module.setting;

public final class ColorSetting extends Setting<Integer> {
    private final boolean alpha;
    private float hue;
    private float saturation;
    private float brightness;
    private boolean expanded;
    private float expandProgress;

    public ColorSetting(String name, int defaultArgb, boolean alpha) {
        super(name, alpha ? defaultArgb : defaultArgb | 0xFF000000);
        this.alpha = alpha;
        syncHsbFromArgb(this.value);
    }

    public ColorSetting(String name, int defaultArgb) {
        this(name, defaultArgb, true);
    }

    @Override
    protected Integer sanitize(Integer newValue) {
        if (newValue == null) {
            return defaultValue();
        }
        return alpha ? newValue : newValue | 0xFF000000;
    }

    public boolean hasAlpha() {
        return alpha;
    }

    public int argb() {
        return value;
    }

    public int getArgb() {
        return value;
    }

    @Override
    public void set(Integer newValue) {
        super.set(newValue);
        syncHsbFromArgb(this.value);
    }

    public void setArgb(int argb) {
        set(argb);
    }

    private void syncHsbFromArgb(int argb) {
        float[] hsb = java.awt.Color.RGBtoHSB((argb >>> 16) & 0xFF, (argb >>> 8) & 0xFF, argb & 0xFF, null);
        if (hsb[1] > 0.001f || this.hue == 0.0f) {
            this.hue = hsb[0] * 360.0f;
        }
        this.saturation = hsb[1];
        this.brightness = hsb[2];
    }

    private void applyHsb() {
        float h = ((hue % 360.0f) + 360.0f) % 360.0f / 360.0f;
        int rgb = java.awt.Color.HSBtoRGB(h,
                Math.max(0.0f, Math.min(1.0f, saturation)),
                Math.max(0.0f, Math.min(1.0f, brightness)));
        int a = getAlpha();
        super.set((rgb & 0x00FFFFFF) | (a << 24));
        syncHsbFromArgb(this.value);
    }

    public float getHue() {
        return hue;
    }

    public void setHue(float hue) {
        this.hue = ((hue % 360.0f) + 360.0f) % 360.0f;
        applyHsb();
    }

    public float getSaturation() {
        return saturation;
    }

    public float getBrightness() {
        return brightness;
    }

    public void setHsb(float hueDeg, float saturation, float brightness) {
        this.hue = ((hueDeg % 360.0f) + 360.0f) % 360.0f;
        this.saturation = Math.max(0.0f, Math.min(1.0f, saturation));
        this.brightness = Math.max(0.0f, Math.min(1.0f, brightness));
        applyHsb();
    }

    public int getAlpha() {
        return alpha ? (value >>> 24) & 0xFF : 255;
    }

    public void setAlpha(int newAlpha) {
        if (alpha) {
            int clamped = Math.max(0, Math.min(255, newAlpha));
            super.set((value & 0x00FFFFFF) | (clamped << 24));
            syncHsbFromArgb(this.value);
        }
    }

    public boolean isAllowAlpha() {
        return alpha;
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

    public float getExpandProgress() {
        return expandProgress;
    }

    public void setExpandProgress(float expandProgress) {
        this.expandProgress = expandProgress;
    }
}
