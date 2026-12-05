package aquamarine.aquamarine2.client.setting;

import aquamarine.aquamarine2.client.util.I18nClient;

import java.util.List;

public final class ModeSetting extends Setting<Integer> {
    public record Option(String id, String ru, String en) {
        public String label() {
            return I18nClient.tr(ru, en);
        }
    }

    private final List<Option> options;

    public ModeSetting(String id, String nameRu, String nameEn, int defaultIndex, Option... opts) {
        super(id, nameRu, nameEn, Math.max(0, Math.min(opts.length - 1, defaultIndex)));
        this.options = List.of(opts);
    }

    public List<Option> options() {
        return options;
    }

    @Override
    public void set(Integer newIndex) {
        if (newIndex != null && !options.isEmpty()) {
            int n = options.size();
            int idx = ((newIndex % n) + n) % n;
            this.value = idx;
        }
    }

    public void next() {
        set(value + 1);
    }

    public void previous() {
        set(value - 1);
    }

    public Option current() {
        return options.get(value);
    }

    public boolean is(String optionId) {
        return current().id().equalsIgnoreCase(optionId);
    }
}
