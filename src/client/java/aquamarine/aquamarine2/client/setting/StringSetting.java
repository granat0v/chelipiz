package aquamarine.aquamarine2.client.setting;

public final class StringSetting extends Setting<String> {
    private final int maxLength;

    public StringSetting(String id, String nameRu, String nameEn, String defaultValue, int maxLength) {
        super(id, nameRu, nameEn, defaultValue != null ? defaultValue : "");
        this.maxLength = Math.max(4, maxLength);
    }

    public int maxLength() {
        return maxLength;
    }

    @Override
    public void set(String newValue) {
        if (newValue == null) {
            this.value = "";
            return;
        }
        this.value = newValue.length() > maxLength ? newValue.substring(0, maxLength) : newValue;
    }
}
