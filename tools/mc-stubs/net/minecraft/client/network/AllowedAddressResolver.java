package net.minecraft.client.network;

import com.google.common.annotations.VisibleForTesting;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Optional;

public class AllowedAddressResolver {
	public static AllowedAddressResolver DEFAULT;
	private AddressResolver addressResolver;
	private RedirectResolver redirectResolver;
	private BlockListChecker blockListChecker;
	public AllowedAddressResolver(AddressResolver addressResolver, RedirectResolver redirectResolver, BlockListChecker blockListChecker) { throw new UnsupportedOperationException(); }
	public Optional<Address> resolve(ServerAddress address) { throw new UnsupportedOperationException(); }
	public AllowedAddressResolver() {}
}
