package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import java.util.List;

public record RealmsSettingDto(String name, String value) implements RealmsSerializable {
	public static RealmsSettingDto ofHardcore(boolean hardcore) { throw new UnsupportedOperationException(); }
	public static boolean isHardcore(List<RealmsSettingDto> settings) { throw new UnsupportedOperationException(); }
}
