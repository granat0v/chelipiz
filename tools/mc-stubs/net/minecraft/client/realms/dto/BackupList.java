package net.minecraft.client.realms.dto;

import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.LenientJsonParser;
import org.slf4j.Logger;
import java.util.ArrayList;
import java.util.List;

public record BackupList(List<Backup> backups) {
	private static Logger LOGGER;
	public static BackupList parse(String json) { throw new UnsupportedOperationException(); }
}
