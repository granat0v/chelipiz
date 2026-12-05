package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import java.util.List;

public record PingResult(List<RegionPingResult> pingResults, List<Long> worldIds) implements RealmsSerializable {
}
