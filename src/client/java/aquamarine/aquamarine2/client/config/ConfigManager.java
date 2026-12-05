package aquamarine.aquamarine2.client.config;

import aquamarine.aquamarine2.Aquamarine2;
import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.hud.HudWidget;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.render.FontManager;
import aquamarine.aquamarine2.client.render.RenderEngine;
import aquamarine.aquamarine2.client.setting.BooleanSetting;
import aquamarine.aquamarine2.client.setting.ColorSetting;
import aquamarine.aquamarine2.client.setting.KeybindSetting;
import aquamarine.aquamarine2.client.setting.ModeSetting;
import aquamarine.aquamarine2.client.setting.NumberSetting;
import aquamarine.aquamarine2.client.setting.Setting;
import aquamarine.aquamarine2.client.setting.StringSetting;
import aquamarine.aquamarine2.client.theme.VisualStyleSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.I18nClient;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String SHARE_PREFIX = "AQM1:";

    private String currentProfileName = "default";

    public Path baseDir() {
        return FabricLoader.getInstance().getConfigDir().resolve("aquamarine2");
    }

    public Path profilesDir() {
        return baseDir().resolve("configs");
    }

    public String currentProfileName() {
        return currentProfileName;
    }

    public List<String> listProfiles() {
        List<String> names = new ArrayList<>();
        Path dir = profilesDir();
        if (Files.isDirectory(dir)) {
            try (Stream<Path> stream = Files.list(dir)) {
                stream.filter(p -> p.toString().endsWith(".json"))
                        .forEach(p -> {
                            String fn = p.getFileName().toString();
                            names.add(fn.substring(0, fn.length() - 5));
                        });
            } catch (IOException ignored) {
            }
        }
        if (!names.contains("default")) {
            names.addFirst("default");
        } else {
            Collections.sort(names);
        }
        return names;
    }

    public void saveActive() {
        saveToPath(baseDir().resolve("active.json"));
    }

    public void loadActive() {
        Path activeFile = baseDir().resolve("active.json");
        if (Files.exists(activeFile)) {
            loadFromPath(activeFile, true);
        } else {
            saveActive();
            saveProfile("default");
        }
    }

    public void saveProfile(String rawName) {
        String safe = sanitizeName(rawName);
        if (safe.isEmpty()) safe = "default";
        currentProfileName = safe;
        saveToPath(profilesDir().resolve(safe + ".json"));
        saveActive();
    }

    public boolean loadProfile(String rawName) {
        String safe = sanitizeName(rawName);
        Path p = profilesDir().resolve(safe + ".json");
        if (!Files.exists(p)) {
            return false;
        }
        boolean ok = loadFromPath(p, true);
        if (ok) {
            currentProfileName = safe;
            saveActive();
        }
        return ok;
    }

    public boolean deleteProfile(String rawName) {
        String safe = sanitizeName(rawName);
        if ("default".equalsIgnoreCase(safe)) {
            return false;
        }
        try {
            boolean deleted = Files.deleteIfExists(profilesDir().resolve(safe + ".json"));
            if (deleted && currentProfileName.equalsIgnoreCase(safe)) {
                currentProfileName = "default";
            }
            return deleted;
        } catch (IOException e) {
            return false;
        }
    }

    public String exportShareCode() {
        JsonObject root = serializeState(false);
        byte[] jsonBytes = GSON.toJson(root).getBytes(StandardCharsets.UTF_8);
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            try (GZIPOutputStream gz = new GZIPOutputStream(baos)) {
                gz.write(jsonBytes);
            }
            return SHARE_PREFIX + Base64.getUrlEncoder().withoutPadding().encodeToString(baos.toByteArray());
        } catch (IOException e) {
            return "";
        }
    }

    public boolean importShareCode(String code) {
        if (code == null) return false;
        String trimmed = code.trim();
        if (!trimmed.startsWith(SHARE_PREFIX)) return false;
        try {
            byte[] compressed = Base64.getUrlDecoder().decode(trimmed.substring(SHARE_PREFIX.length()));
            try (GZIPInputStream gz = new GZIPInputStream(new ByteArrayInputStream(compressed))) {
                String json = new String(gz.readAllBytes(), StandardCharsets.UTF_8);
                JsonObject root = JsonParser.parseString(json).getAsJsonObject();
                deserializeState(root, false);
                saveActive();
                return true;
            }
        } catch (Exception e) {
            return false;
        }
    }

    private void saveToPath(Path path) {
        try {
            Files.createDirectories(path.getParent());
            JsonObject root = serializeState(true);
            Files.writeString(path, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (IOException e) {
            Aquamarine2.LOGGER.warn("Failed saving config {}", path, e);
        }
    }

    private boolean loadFromPath(Path path, boolean includeBindsAndHud) {
        try {
            String raw = Files.readString(path, StandardCharsets.UTF_8);
            JsonObject root = JsonParser.parseString(raw).getAsJsonObject();
            deserializeState(root, includeBindsAndHud);
            return true;
        } catch (Exception e) {
            Aquamarine2.LOGGER.warn("Failed loading config {}", path, e);
            return false;
        }
    }

    private JsonObject serializeState(boolean includePrivateState) {
        Aquamarine2Client app = Aquamarine2Client.INSTANCE;
        JsonObject root = new JsonObject();
        root.addProperty("profile", currentProfileName);
        root.addProperty("theme", app.themes().getActiveTheme().id());
        root.addProperty("lang", I18nClient.getLang().name());
        root.addProperty("primaryFont", RenderEngine.INSTANCE.fonts().getActiveFamily().name());
        root.addProperty("fontSizeOffset", RenderEngine.INSTANCE.fonts().getSizeOffset());
        root.addProperty("animSpeed", Anim.getGlobalSpeedMultiplier());
        root.addProperty("reducedMotion", Anim.isReducedMotion());
        root.addProperty("notifications", NotificationManager.INSTANCE.isEnabled());

        if (includePrivateState) {
            root.addProperty("guiWinW", app.clickGui().windowWidth());
            root.addProperty("guiWinH", app.clickGui().windowHeight());
        }

        // Visual style (Blur, Waves, Soft Shadow, Glass)
        VisualStyleSettings st = app.themes().style();
        JsonObject styleObj = new JsonObject();
        styleObj.addProperty("blurEnabled", st.blurEnabled);
        styleObj.addProperty("blurRadius", st.blurRadius);
        styleObj.addProperty("glassOpacity", st.glassOpacity);
        styleObj.addProperty("headerToneExtra", st.headerToneExtra);
        styleObj.addProperty("cornerRadius", st.cornerRadius);
        styleObj.addProperty("borderOpacity", st.borderOpacity);
        styleObj.addProperty("wavesEnabled", st.wavesEnabled);
        styleObj.addProperty("waveIntensity", st.waveIntensity);
        styleObj.addProperty("waveSpeed", st.waveSpeed);
        styleObj.addProperty("waveStrands", st.waveStrands);
        styleObj.addProperty("waveHarmonics", st.waveHarmonics);
        styleObj.addProperty("waveShimmer", st.waveShimmer);
        styleObj.addProperty("wavesOnCards", st.wavesOnCards);
        styleObj.addProperty("wavesOnHud", st.wavesOnHud);
        styleObj.addProperty("shadowEnabled", st.shadowEnabled);
        styleObj.addProperty("shadowBlur", st.shadowBlur);
        styleObj.addProperty("shadowSpread", st.shadowSpread);
        styleObj.addProperty("shadowOpacity", st.shadowOpacity);
        styleObj.addProperty("shadowOffsetY", st.shadowOffsetY);
        styleObj.addProperty("shadowTintMode", st.shadowTintMode.name());
        styleObj.addProperty("customShadowColor", st.customShadowColor);
        styleObj.addProperty("dockGlowStrength", st.dockGlowStrength);
        styleObj.addProperty("autoCenterWindow", st.autoCenterWindow);
        styleObj.addProperty("guiScale", st.guiScale);
        root.add("style", styleObj);

        // Modules
        JsonObject modsObj = new JsonObject();
        for (Module m : app.modules().all()) {
            JsonObject mo = new JsonObject();
            mo.addProperty("enabled", m.isEnabled() && m.keybind().bindMode() != KeybindSetting.BindMode.HOLD);
            mo.addProperty("favorite", m.isFavorite());
            mo.addProperty("arrayList", m.isShownInArrayList());
            if (includePrivateState) {
                mo.addProperty("key", m.keybind().get());
                mo.addProperty("bindMode", m.keybind().bindMode().name());
            }
            JsonObject settingsObj = new JsonObject();
            for (Setting<?> s : m.settings()) {
                writeSetting(settingsObj, s);
            }
            mo.add("settings", settingsObj);
            modsObj.add(m.id(), mo);
        }
        root.add("modules", modsObj);

        // HUD Widgets
        if (includePrivateState) {
            JsonObject hudObj = new JsonObject();
            for (HudWidget w : app.hud().all()) {
                JsonObject wo = new JsonObject();
                wo.addProperty("enabled", w.isEnabled());
                wo.addProperty("anchorX", w.anchorX());
                wo.addProperty("anchorY", w.anchorY());
                wo.addProperty("scale", w.scale());
                JsonObject wsObj = new JsonObject();
                for (Setting<?> s : w.settings()) {
                    writeSetting(wsObj, s);
                }
                wo.add("settings", wsObj);
                hudObj.add(w.id(), wo);
            }
            root.add("hud", hudObj);
        }

        return root;
    }

    private void deserializeState(JsonObject root, boolean includePrivateState) {
        Aquamarine2Client app = Aquamarine2Client.INSTANCE;

        if (root.has("profile")) currentProfileName = root.get("profile").getAsString();
        if (root.has("theme")) app.themes().setActiveThemeById(root.get("theme").getAsString());
        if (root.has("lang")) {
            try {
                I18nClient.setLang(I18nClient.Lang.valueOf(root.get("lang").getAsString()));
            } catch (Exception ignored) {}
        }
        if (root.has("primaryFont")) {
            try {
                RenderEngine.INSTANCE.fonts().setActiveFamily(FontManager.PrimaryFamily.valueOf(root.get("primaryFont").getAsString()));
            } catch (Exception ignored) {}
        }
        if (root.has("fontSizeOffset")) RenderEngine.INSTANCE.fonts().setSizeOffset(root.get("fontSizeOffset").getAsFloat());
        if (root.has("animSpeed")) Anim.setGlobalSpeedMultiplier(root.get("animSpeed").getAsFloat());
        if (root.has("reducedMotion")) Anim.setReducedMotion(root.get("reducedMotion").getAsBoolean());
        if (root.has("notifications")) NotificationManager.INSTANCE.setEnabled(root.get("notifications").getAsBoolean());

        if (includePrivateState && root.has("guiWinW") && root.has("guiWinH")) {
            app.clickGui().setWindowDimensions(root.get("guiWinW").getAsFloat(), root.get("guiWinH").getAsFloat());
        }

        if (root.has("style") && root.get("style").isJsonObject()) {
            JsonObject so = root.getAsJsonObject("style");
            VisualStyleSettings st = app.themes().style();
            if (so.has("blurEnabled")) st.blurEnabled = so.get("blurEnabled").getAsBoolean();
            if (so.has("blurRadius")) st.blurRadius = so.get("blurRadius").getAsFloat();
            if (so.has("glassOpacity")) st.glassOpacity = so.get("glassOpacity").getAsFloat();
            if (so.has("headerToneExtra")) st.headerToneExtra = so.get("headerToneExtra").getAsFloat();
            if (so.has("cornerRadius")) st.cornerRadius = so.get("cornerRadius").getAsFloat();
            if (so.has("borderOpacity")) st.borderOpacity = so.get("borderOpacity").getAsFloat();
            if (so.has("wavesEnabled")) st.wavesEnabled = so.get("wavesEnabled").getAsBoolean();
            if (so.has("waveIntensity")) st.waveIntensity = so.get("waveIntensity").getAsFloat();
            if (so.has("waveSpeed")) st.waveSpeed = so.get("waveSpeed").getAsFloat();
            if (so.has("waveStrands")) st.waveStrands = so.get("waveStrands").getAsInt();
            if (so.has("waveHarmonics")) st.waveHarmonics = so.get("waveHarmonics").getAsFloat();
            if (so.has("waveShimmer")) st.waveShimmer = so.get("waveShimmer").getAsFloat();
            if (so.has("wavesOnCards")) st.wavesOnCards = so.get("wavesOnCards").getAsBoolean();
            if (so.has("wavesOnHud")) st.wavesOnHud = so.get("wavesOnHud").getAsBoolean();
            if (so.has("shadowEnabled")) st.shadowEnabled = so.get("shadowEnabled").getAsBoolean();
            if (so.has("shadowBlur")) st.shadowBlur = so.get("shadowBlur").getAsFloat();
            if (so.has("shadowSpread")) st.shadowSpread = so.get("shadowSpread").getAsFloat();
            if (so.has("shadowOpacity")) st.shadowOpacity = so.get("shadowOpacity").getAsFloat();
            if (so.has("shadowOffsetY")) st.shadowOffsetY = so.get("shadowOffsetY").getAsFloat();
            if (so.has("shadowTintMode")) {
                try {
                    st.shadowTintMode = VisualStyleSettings.ShadowTintMode.valueOf(so.get("shadowTintMode").getAsString());
                } catch (Exception ignored) {}
            }
            if (so.has("customShadowColor")) st.customShadowColor = so.get("customShadowColor").getAsInt();
            if (so.has("dockGlowStrength")) st.dockGlowStrength = so.get("dockGlowStrength").getAsFloat();
            if (so.has("autoCenterWindow")) st.autoCenterWindow = so.get("autoCenterWindow").getAsBoolean();
            if (so.has("guiScale")) st.guiScale = so.get("guiScale").getAsFloat();
        }

        if (root.has("modules") && root.get("modules").isJsonObject()) {
            JsonObject modsObj = root.getAsJsonObject("modules");
            for (Module m : app.modules().all()) {
                if (!modsObj.has(m.id())) continue;
                JsonObject mo = modsObj.getAsJsonObject(m.id());
                if (mo.has("enabled")) m.setEnabledSilent(mo.get("enabled").getAsBoolean(), false);
                if (mo.has("favorite")) m.setFavorite(mo.get("favorite").getAsBoolean());
                if (mo.has("arrayList")) m.setShownInArrayList(mo.get("arrayList").getAsBoolean());
                if (includePrivateState) {
                    if (mo.has("key")) m.keybind().set(mo.get("key").getAsInt());
                    if (mo.has("bindMode")) {
                        try {
                            m.keybind().setBindMode(KeybindSetting.BindMode.valueOf(mo.get("bindMode").getAsString()));
                        } catch (Exception ignored) {}
                    }
                }
                if (mo.has("settings") && mo.get("settings").isJsonObject()) {
                    JsonObject so = mo.getAsJsonObject("settings");
                    for (Setting<?> s : m.settings()) {
                        readSetting(so, s);
                    }
                }
            }
        }

        if (includePrivateState && root.has("hud") && root.get("hud").isJsonObject()) {
            JsonObject hudObj = root.getAsJsonObject("hud");
            for (HudWidget w : app.hud().all()) {
                if (!hudObj.has(w.id())) continue;
                JsonObject wo = hudObj.getAsJsonObject(w.id());
                if (wo.has("enabled")) w.setEnabled(wo.get("enabled").getAsBoolean());
                if (wo.has("anchorX") && wo.has("anchorY")) {
                    w.setAnchor(wo.get("anchorX").getAsFloat(), wo.get("anchorY").getAsFloat());
                }
                if (wo.has("scale")) w.setScale(wo.get("scale").getAsFloat());
                if (wo.has("settings") && wo.get("settings").isJsonObject()) {
                    JsonObject wso = wo.getAsJsonObject("settings");
                    for (Setting<?> s : w.settings()) {
                        readSetting(wso, s);
                    }
                }
            }
        }
    }

    private static void writeSetting(JsonObject obj, Setting<?> s) {
        if (s instanceof BooleanSetting bs) obj.addProperty(s.id(), bs.get());
        else if (s instanceof NumberSetting ns) obj.addProperty(s.id(), ns.get());
        else if (s instanceof ModeSetting ms) obj.addProperty(s.id(), ms.get());
        else if (s instanceof ColorSetting cs) obj.addProperty(s.id(), cs.get());
        else if (s instanceof KeybindSetting ks) obj.addProperty(s.id(), ks.get());
        else if (s instanceof StringSetting ss) obj.addProperty(s.id(), ss.get());
    }

    private static void readSetting(JsonObject obj, Setting<?> s) {
        if (!obj.has(s.id())) return;
        JsonElement el = obj.get(s.id());
        try {
            if (s instanceof BooleanSetting bs) bs.set(el.getAsBoolean());
            else if (s instanceof NumberSetting ns) ns.set(el.getAsDouble());
            else if (s instanceof ModeSetting ms) ms.set(el.getAsInt());
            else if (s instanceof ColorSetting cs) cs.set(el.getAsInt());
            else if (s instanceof KeybindSetting ks) ks.set(el.getAsInt());
            else if (s instanceof StringSetting ss) ss.set(el.getAsString());
        } catch (Exception ignored) {
        }
    }

    private static String sanitizeName(String input) {
        if (input == null) return "";
        return input.trim().replaceAll("[^a-zA-Z0-9а-яА-ЯёЁ_\\- ]", "").trim();
    }
}
