package net.minecraft.client.network;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import java.util.Hashtable;
import java.util.Optional;

public interface RedirectResolver {
	public static final Logger LOGGER = null;
	public static final RedirectResolver INVALID = null;
	Optional<ServerAddress> lookupRedirect(ServerAddress address);
	static RedirectResolver createSrv() { throw new UnsupportedOperationException(); }
}
