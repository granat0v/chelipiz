package net.minecraft.resource;

import net.minecraft.util.Identifier;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Optional;

public interface ResourceFactory {
	public static final ResourceFactory MISSING = null;
	Optional<Resource> getResource(Identifier id);
	default Resource getResourceOrThrow(Identifier id) throws FileNotFoundException { throw new UnsupportedOperationException(); }
	default InputStream open(Identifier id) throws IOException { throw new UnsupportedOperationException(); }
	default BufferedReader openAsReader(Identifier id) throws IOException { throw new UnsupportedOperationException(); }
	static ResourceFactory fromMap(Map<Identifier, Resource> map) { throw new UnsupportedOperationException(); }
}
