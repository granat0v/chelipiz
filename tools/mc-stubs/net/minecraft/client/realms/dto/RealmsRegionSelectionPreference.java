package net.minecraft.client.realms.dto;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import org.jspecify.annotations.Nullable;

public class RealmsRegionSelectionPreference implements RealmsSerializable {
	public static RealmsRegionSelectionPreference DEFAULT;
	public RegionSelectionMethod selectionMethod;
	public RealmsRegion preferredRegion;
	public RealmsRegionSelectionPreference(RegionSelectionMethod regionSelectionMethod, RealmsRegion realmsRegion) { throw new UnsupportedOperationException(); }
	public RealmsRegionSelectionPreference copy() { throw new UnsupportedOperationException(); }
	public RealmsRegionSelectionPreference() {}
}
