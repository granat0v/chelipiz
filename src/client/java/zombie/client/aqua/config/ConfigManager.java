package zombie.client.aqua.config;

import zombie.client.aqua.GuiSettings;
import zombie.client.aqua.TopHud;
import zombie.client.aqua.hud.HudManager;
import zombie.client.aqua.hud.HudPanelBox;
import zombie.client.module.Module;
import zombie.client.module.ModuleManager;
import zombie.client.module.setting.ElementGroupSetting;
import zombie.client.module.setting.Setting;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Persists the windowed GUI+HUD shell state (window geometry, holder settings, HUD panel positions)
 * into {@code config/zombie/gui.json}. Module states keep living in {@code modules.json} via
 * {@link ModuleManager}; {@link #save()} writes both so GUI actions can call one method.
 */
public final class ConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("zombie")
            .resolve("gui.json");

    private ConfigManager() {
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            JsonObject root = new JsonObject();

            GuiSettings ui = GuiSettings.INSTANCE;
            JsonObject layout = new JsonObject();
            layout.addProperty("windowWidth", ui.getWindowWidth());
            layout.addProperty("windowHeight", ui.getWindowHeight());
            layout.addProperty("windowX", ui.getWindowX());
            layout.addProperty("windowY", ui.getWindowY());
            layout.addProperty("preset", ui.getActivePreset());
            root.add("layout", layout);

            JsonObject hudObj = new JsonObject();
            for (HudPanelBox box : HudManager.INSTANCE.getAllBoxes()) {
                JsonObject bObj = new JsonObject();
                bObj.addProperty("normX", box.getNormX());
                bObj.addProperty("normY", box.getNormY());
                bObj.addProperty("scale", box.getScale());
                hudObj.add(box.getId(), bObj);
            }
            root.add("hudPositions", hudObj);

            JsonObject cardsObj = new JsonObject();
            for (Module card : ui.getCards()) {
                JsonObject settingsObj = new JsonObject();
                for (Setting<?> setting : card.settings()) {
                    ModuleManager.write(settingsObj, setting);
                }
                cardsObj.add(card.name(), settingsObj);
            }
            root.add("guiCards", cardsObj);

            Files.writeString(CONFIG_PATH, GSON.toJson(root), StandardCharsets.UTF_8);
        } catch (Exception e) {
            TopHud.LOGGER.error("Failed saving GUI config", e);
        }
        ModuleManager.save();
    }

    private static void readTree(Setting<?> setting, JsonObject settingsObj) {
        if (setting instanceof ElementGroupSetting group) {
            readTree(group.getToggleSetting(), settingsObj);
            for (Setting<?> child : group.getSubSettings()) {
                readTree(child, settingsObj);
            }
            return;
        }
        if (settingsObj.has(setting.name())) {
            ModuleManager.read(setting, settingsObj.get(setting.name()));
        }
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            return;
        }
        try {
            String raw = Files.readString(CONFIG_PATH, StandardCharsets.UTF_8);
            JsonObject root = JsonParser.parseString(raw).getAsJsonObject();

            GuiSettings ui = GuiSettings.INSTANCE;
            if (root.has("layout") && root.get("layout").isJsonObject()) {
                JsonObject layout = root.getAsJsonObject("layout");
                if (layout.has("windowWidth")) {
                    ui.setWindowWidth(layout.get("windowWidth").getAsFloat());
                }
                if (layout.has("windowHeight")) {
                    ui.setWindowHeight(layout.get("windowHeight").getAsFloat());
                }
                if (layout.has("windowX")) {
                    ui.setWindowX(layout.get("windowX").getAsFloat());
                }
                if (layout.has("windowY")) {
                    ui.setWindowY(layout.get("windowY").getAsFloat());
                }
                if (layout.has("preset")) {
                    ui.setActivePreset(layout.get("preset").getAsString());
                }
            }

            if (root.has("hudPositions") && root.get("hudPositions").isJsonObject()) {
                JsonObject hudObj = root.getAsJsonObject("hudPositions");
                for (HudPanelBox box : HudManager.INSTANCE.getAllBoxes()) {
                    if (hudObj.has(box.getId()) && hudObj.get(box.getId()).isJsonObject()) {
                        JsonObject bObj = hudObj.getAsJsonObject(box.getId());
                        if (bObj.has("normX")) {
                            box.setNormX(bObj.get("normX").getAsFloat());
                        }
                        if (bObj.has("normY")) {
                            box.setNormY(bObj.get("normY").getAsFloat());
                        }
                        if (bObj.has("scale")) {
                            box.setScale(bObj.get("scale").getAsFloat());
                        }
                    }
                }
            }

            if (root.has("guiCards") && root.get("guiCards").isJsonObject()) {
                JsonObject cardsObj = root.getAsJsonObject("guiCards");
                for (Module card : ui.getCards()) {
                    if (!cardsObj.has(card.name()) || !cardsObj.get(card.name()).isJsonObject()) {
                        continue;
                    }
                    JsonObject settingsObj = cardsObj.getAsJsonObject(card.name());
                    for (Setting<?> setting : card.settings()) {
                        readTree(setting, settingsObj);
                    }
                }
            }
        } catch (Exception e) {
            TopHud.LOGGER.error("Failed loading GUI config", e);
        }
    }
}
