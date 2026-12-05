package net.minecraft.client.realms.dto;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.mojang.util.UUIDTypeAdapter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.RealmsSerializable;
import java.util.UUID;

public class PlayerInfo extends ValueObject implements RealmsSerializable {
	public String name;
	public UUID uuid;
	public boolean operator;
	public boolean accepted;
	public boolean online;
	public PlayerInfo(String name, UUID uuid, boolean operator, boolean accepted, boolean online) { throw new UnsupportedOperationException(); }
	public PlayerInfo() {}
}
