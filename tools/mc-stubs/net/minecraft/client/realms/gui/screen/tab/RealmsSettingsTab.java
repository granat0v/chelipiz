package net.minecraft.client.realms.gui.screen.tab;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.tab.GridScreenTab;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.*;
import net.minecraft.client.realms.ServiceQuality;
import net.minecraft.client.realms.dto.RealmsRegion;
import net.minecraft.client.realms.dto.RealmsRegionSelectionPreference;
import net.minecraft.client.realms.dto.RealmsServer;
import net.minecraft.client.realms.dto.RegionSelectionMethod;
import net.minecraft.client.realms.gui.RealmsPopups;
import net.minecraft.client.realms.gui.screen.RealmsConfigureWorldScreen;
import net.minecraft.client.realms.gui.screen.RealmsRegionPreferenceScreen;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class RealmsSettingsTab extends GridScreenTab implements RealmsUpdatableTab {
	private static int TEXT_FIELD_WIDTH;
	private static int SPACING;
	private static int ROW_SPACING;
	private static int COLOR_INVALID_NAME;
	private static int COLOR_VALID_NAME;
	public static Text TITLE_TEXT;
	private static Text WORLD_NAME_TEXT;
	private static Text DESCRIPTION_TEXT;
	private static Text REGION_PREFERENCE_TEXT;
	private static Tooltip WHITESPACE_TOOLTIP;
	private RealmsConfigureWorldScreen screen;
	private MinecraftClient client;
	private RealmsServer server;
	private Map<RealmsRegion, ServiceQuality> availableRegions;
	public ButtonWidget switchStateButton;
	private TextFieldWidget descriptionTextField;
	private TextFieldWidget worldNameTextField;
	private TextWidget regionText;
	private IconWidget serviceQualityIcon;
	private RealmsSettingsTab.Region region;
	public RealmsSettingsTab(RealmsConfigureWorldScreen screen, MinecraftClient client, RealmsServer realmsServer, Map<RealmsRegion, ServiceQuality> availableRegions) { throw new UnsupportedOperationException(); }
	private static MutableText getRegionText(RealmsSettingsTab.Region region) { throw new UnsupportedOperationException(); }
	private static Identifier getQualityIcon(RealmsSettingsTab.Region region, Map<RealmsRegion, ServiceQuality> qualityByRegion) { throw new UnsupportedOperationException(); }
	private boolean isWorldNameValid() { throw new UnsupportedOperationException(); }
	private void showRegionPreferenceScreen() { throw new UnsupportedOperationException(); }
	private void onRegionChanged(RegionSelectionMethod selectionMethod, RealmsRegion selectedRegion) { throw new UnsupportedOperationException(); }
	private void refreshRegionText() { throw new UnsupportedOperationException(); }
	public void onLoaded(RealmsServer updatedServer) { throw new UnsupportedOperationException(); }
	public void update(RealmsServer updatedServer) { throw new UnsupportedOperationException(); }
	public void onUnloaded(RealmsServer updatedServer) { throw new UnsupportedOperationException(); }
	public void saveSettings() { throw new UnsupportedOperationException(); }
	public record Region(RegionSelectionMethod preference, RealmsRegion region) {
	}
	public RealmsSettingsTab() {}
}
