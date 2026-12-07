package aquamarine.aquamarine2.client.module.setting;


import java.util.function.IntPredicate;

/**
 * Free-form text value. Hidden state (such as the order of HUD element parts) by default; {@link #editable}
 * turns it into a text field in the menus.
 */
public final class StringSetting extends Setting<String> {
    private int maxLength = Integer.MAX_VALUE;
    private boolean editable;
    private IntPredicate filter = cp -> true;
    private boolean allowEmpty = true;

    public StringSetting(String name, String defaultValue) {
        super(name, defaultValue);
    }

    /** Shows a text field for this value, limited to {@code maxLength} characters that pass {@code filter}. */
    public StringSetting editable(int maxLength, IntPredicate filter) {
        this.editable = true;
        this.maxLength = maxLength;
        this.filter = filter;
        return this;
    }

    /** An empty value falls back to the default. */
    public StringSetting notEmpty() {
        this.allowEmpty = false;
        return this;
    }

    public boolean isEditable() {
        return editable;
    }

    public int getMaxLength() {
        return maxLength;
    }

    public IntPredicate getFilter() {
        return filter;
    }

    @Override
    protected String sanitize(String newValue) {
        if (newValue == null) {
            return getDefault();
        }
        if (editable) {
            StringBuilder clean = new StringBuilder();
            newValue.codePoints().filter(filter).limit(maxLength).forEach(clean::appendCodePoint);
            newValue = clean.toString();
        }
        if (!allowEmpty && newValue.isEmpty()) {
            return getDefault();
        }
        return newValue;
    }
}
