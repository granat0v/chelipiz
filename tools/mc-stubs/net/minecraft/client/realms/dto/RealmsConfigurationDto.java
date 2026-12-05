package net.minecraft.client.realms.dto;

import com.google.gson.annotations.SerializedName;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import org.jspecify.annotations.Nullable;
import java.util.List;

public record RealmsConfigurationDto(RealmsOptionsDto options, List<RealmsSettingDto> settings, RealmsRegionSelectionPreference regionSelectionPreference, RealmsDescriptionDto description) implements RealmsSerializable {
}
