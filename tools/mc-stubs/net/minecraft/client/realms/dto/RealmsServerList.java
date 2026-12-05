package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.CheckedGson;
import net.minecraft.client.realms.RealmsSerializable;
import org.slf4j.Logger;
import java.util.List;

public record RealmsServerList(List<RealmsServer> servers) implements RealmsSerializable {
	private static Logger LOGGER;
	public static RealmsServerList parse(CheckedGson gson, String json) { throw new UnsupportedOperationException(); }
}
