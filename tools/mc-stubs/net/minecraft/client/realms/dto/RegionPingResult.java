package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import java.util.Locale;

public record RegionPingResult(String regionName, int ping) implements RealmsSerializable {
	public String toString() { throw new UnsupportedOperationException(); }
}
