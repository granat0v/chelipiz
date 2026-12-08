package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BindSetting;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.module.setting.Setting;
import net.minecraft.client.MinecraftClient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Everything changed in the ClickGui, newest first: settings and modules switched on or off. Ctrl+Z steps back,
 * Ctrl+Shift+Z or Ctrl+Y forward again. A slider drag or a colour pick is one step (changes of the same setting
 * within a moment are merged). Only changes made while the menu is open are recorded.
 */
public final class SettingsHistory {
    private static final int LIMIT = 120;
    private static final long MERGE_MS = 900L;

    /** One step: a setting from {@code before} to {@code after}, or a module switched ({@code module} set). */
    public static final class Entry {
        final Setting<?> setting;
        final Module module;
        final Object before;
        Object after;
        long at;

        Entry(Setting<?> setting, Module module, Object before, Object after) {
            this.setting = setting;
            this.module = module;
            this.before = before;
            this.after = after;
            this.at = System.currentTimeMillis();
        }

        /** "Trails", or the module the setting belongs to. */
        public String owner() {
            if (setting == null) {
                return module.name();
            }
            Module m = ownerOf(setting);
            return m != null ? m.name() : "";
        }

        /** "Width: 0.30 → 0.20", "Включён". */
        public String what() {
            if (setting == null) {
                return Boolean.TRUE.equals(after) ? "Включён" : "Выключен";
            }
            return setting.label() + ": " + format(setting, before) + " → " + format(setting, after);
        }

        public long at() {
            return at;
        }
    }

    private static final Deque<Entry> UNDO = new ArrayDeque<>();
    private static final Deque<Entry> REDO = new ArrayDeque<>();
    private static final List<Predicate<Setting<?>>> IGNORED = new ArrayList<>();
    private static Map<Setting<?>, Module> owners;
    private static boolean applying;
    private static boolean installed;

    private SettingsHistory() {
    }

    public static void ignore(Predicate<Setting<?>> filter) {
        IGNORED.add(filter);
    }

    /** Starts listening; called once when the first menu opens. */
    static void install() {
        if (installed) {
            return;
        }
        installed = true;
        Setting.watch(SettingsHistory::onSetting);
        Module.watchToggles(SettingsHistory::onToggle);
    }

    private static boolean recording() {
        return !applying && MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen;
    }

    private static void onSetting(Setting<?> setting, Object before, Object after) {
        if (!recording()) {
            return;
        }
        for (Predicate<Setting<?>> filter : IGNORED) {
            if (filter.test(setting)) {
                return;
            }
        }
        Entry last = UNDO.peekFirst();
        long now = System.currentTimeMillis();
        boolean continuous = setting instanceof NumberSetting || setting instanceof ColorSetting;
        if (last != null && last.setting == setting && continuous && now - last.at < MERGE_MS) {
            last.after = after;
            last.at = now;
            if (java.util.Objects.equals(last.before, last.after)) {
                UNDO.pollFirst();
            }
            return;
        }
        push(new Entry(setting, null, before, after));
    }

    private static void onToggle(Module module, boolean on) {
        if (recording()) {
            push(new Entry(null, module, !on, on));
        }
    }

    private static void push(Entry e) {
        UNDO.addFirst(e);
        REDO.clear();
        while (UNDO.size() > LIMIT) {
            UNDO.pollLast();
        }
    }

    /** Steps back; returns the undone entry or null. */
    public static Entry undo() {
        Entry e = UNDO.pollFirst();
        if (e == null) {
            return null;
        }
        apply(e, e.before);
        REDO.addFirst(e);
        return e;
    }

    /** Steps forward again; returns the entry or null. */
    public static Entry redo() {
        Entry e = REDO.pollFirst();
        if (e == null) {
            return null;
        }
        apply(e, e.after);
        UNDO.addFirst(e);
        return e;
    }

    private static void apply(Entry e, Object value) {
        applying = true;
        try {
            if (e.setting != null) {
                e.setting.setRaw(value);
            } else {
                e.module.setEnabled(Boolean.TRUE.equals(value));
            }
        } finally {
            applying = false;
        }
    }

    public static boolean canUndo() {
        return !UNDO.isEmpty();
    }

    public static boolean canRedo() {
        return !REDO.isEmpty();
    }

    /** The newest {@code n} entries, newest first. */
    public static List<Entry> recent(int n) {
        List<Entry> out = new ArrayList<>(Math.min(n, UNDO.size()));
        for (Entry e : UNDO) {
            if (out.size() >= n) {
                break;
            }
            out.add(e);
        }
        return out;
    }

    public static int size() {
        return UNDO.size();
    }

    public static void clear() {
        UNDO.clear();
        REDO.clear();
    }

    // ------------------------------------------------------------------ text

    static Module ownerOf(Setting<?> setting) {
        if (owners == null) {
            owners = new IdentityHashMap<>();
            for (Module m : ModuleManager.all()) {
                for (Setting<?> s : m.settings()) {
                    owners.put(s, m);
                }
                owners.put(m.bind(), m);
            }
        }
        return owners.get(setting);
    }

    private static String format(Setting<?> setting, Object value) {
        if (setting instanceof BoolSetting) {
            return Boolean.TRUE.equals(value) ? "вкл" : "выкл";
        }
        if (setting instanceof NumberSetting n && value instanceof Double d) {
            int dec = n.decimals();
            return String.format(Locale.ROOT, "%." + dec + "f", d) + n.suffix();
        }
        if (setting instanceof ColorSetting && value instanceof Integer c) {
            return String.format(Locale.ROOT, "#%06X", c & 0xFFFFFF);
        }
        if (setting instanceof BindSetting && value instanceof Integer k) {
            return k < 0 ? "—" : KeyNames.name(k);
        }
        if (setting instanceof MultiSetting && value instanceof Collection<?> c) {
            return c.isEmpty() ? "—" : String.join(", ", c.stream().map(String::valueOf).toList());
        }
        String s = String.valueOf(value);
        return s.length() > 24 ? s.substring(0, 23) + "…" : s;
    }
}
