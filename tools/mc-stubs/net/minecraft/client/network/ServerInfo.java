package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.ServerMetadata;
import net.minecraft.text.Text;
import net.minecraft.util.PngMetadata;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ServerInfo {
	private static Logger LOGGER;
	private static int MAX_FAVICON_SIZE;
	private static int NO_CODE_OF_CONDUCT;
	public String name;
	public String address;
	public Text playerCountLabel;
	public Text label;
	public ServerMetadata.Players players;
	public long ping;
	public int protocolVersion;
	public Text version;
	public List<Text> playerListSummary;
	private ServerInfo.ResourcePackPolicy resourcePackPolicy;
	private byte [] favicon;
	private ServerInfo.ServerType serverType;
	private int acceptedCodeOfConduct;
	private ServerInfo.Status status;
	public ServerInfo(String name, String address, ServerInfo.ServerType serverType) { throw new UnsupportedOperationException(); }
	public NbtCompound toNbt() { throw new UnsupportedOperationException(); }
	public ServerInfo.ResourcePackPolicy getResourcePackPolicy() { throw new UnsupportedOperationException(); }
	public void setResourcePackPolicy(ServerInfo.ResourcePackPolicy resourcePackPolicy) { throw new UnsupportedOperationException(); }
	public static ServerInfo fromNbt(NbtCompound root) { throw new UnsupportedOperationException(); }
	public byte [] getFavicon() { throw new UnsupportedOperationException(); }
	public void setFavicon(byte [] favicon) { throw new UnsupportedOperationException(); }
	public boolean isLocal() { throw new UnsupportedOperationException(); }
	public boolean isRealm() { throw new UnsupportedOperationException(); }
	public ServerInfo.ServerType getServerType() { throw new UnsupportedOperationException(); }
	public boolean hasAcceptedCodeOfConduct(String codeOfConductText) { throw new UnsupportedOperationException(); }
	public void setAcceptedCodeOfConduct(String codeOfConductText) { throw new UnsupportedOperationException(); }
	public void resetAcceptedCodeOfConduct() { throw new UnsupportedOperationException(); }
	public void copyFrom(ServerInfo other) { throw new UnsupportedOperationException(); }
	public void copyWithSettingsFrom(ServerInfo other) { throw new UnsupportedOperationException(); }
	public ServerInfo.Status getStatus() { throw new UnsupportedOperationException(); }
	public void setStatus(ServerInfo.Status status) { throw new UnsupportedOperationException(); }
	public static byte [] validateFavicon(byte [] favicon) { throw new UnsupportedOperationException(); }
	public enum ResourcePackPolicy {
		ENABLED, DISABLED, PROMPT;
		ResourcePackPolicy() {}
		public static MapCodec<ServerInfo.ResourcePackPolicy> CODEC;
		private Text name;
		ResourcePackPolicy(String key) { throw new UnsupportedOperationException(); }
		public Text getName() { throw new UnsupportedOperationException(); }
	}
	public enum ServerType {
		LAN, REALM, OTHER;
	}
	public enum Status {
		INITIAL, PINGING, UNREACHABLE, INCOMPATIBLE, SUCCESSFUL;
	}
	public ServerInfo() {}
}
