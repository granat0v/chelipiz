package net.minecraft.client.network;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import com.mojang.blocklist.BlockListSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.function.Predicate;

public interface BlockListChecker {
	boolean isAllowed(Address address);
	boolean isAllowed(ServerAddress address);
	static BlockListChecker create() { throw new UnsupportedOperationException(); }
}
