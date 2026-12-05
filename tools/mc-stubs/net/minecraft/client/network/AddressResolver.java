package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Optional;

public interface AddressResolver {
	public static final Logger LOGGER = null;
	public static final AddressResolver DEFAULT = null;
	Optional<Address> resolve(ServerAddress address);
}
