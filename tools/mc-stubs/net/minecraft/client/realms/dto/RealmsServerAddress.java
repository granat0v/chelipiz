package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import net.minecraft.client.realms.ServiceQuality;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public record RealmsServerAddress(String address, String resourcePackUrl, String resourcePackHash, RealmsServerAddress.RegionData regionData) implements RealmsSerializable {
	private static Logger LOGGER;
	private static RealmsServerAddress NULL;
	public static RealmsServerAddress parse(CheckedGson gson, String json) { throw new UnsupportedOperationException(); }
	public record RegionData(RealmsRegion region, ServiceQuality serviceQuality) implements RealmsSerializable {
	}
}
