package net.minecraft.data;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.nio.file.Path;

public class DataOutput {
	private Path path;
	public DataOutput(Path path) { throw new UnsupportedOperationException(); }
	public Path getPath() { throw new UnsupportedOperationException(); }
	public Path resolvePath(OutputType outputType) { throw new UnsupportedOperationException(); }
	public PathResolver getResolver(OutputType outputType, String directoryName) { throw new UnsupportedOperationException(); }
	public PathResolver getResolver(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public PathResolver getTagResolver(RegistryKey<? extends Registry<?>> registryRef) { throw new UnsupportedOperationException(); }
	public enum OutputType {
		DATA_PACK, RESOURCE_PACK, REPORTS;
		OutputType() {}
		public String path;
		OutputType(String path) { throw new UnsupportedOperationException(); }
	}
	public static class PathResolver {
		private Path rootPath;
		private String directoryName;
		public PathResolver(DataOutput dataOutput, OutputType outputType, String directoryName) { throw new UnsupportedOperationException(); }
		public Path resolve(Identifier id, String fileExtension) { throw new UnsupportedOperationException(); }
		public Path resolveJson(Identifier id) { throw new UnsupportedOperationException(); }
		public Path resolveJson(RegistryKey<?> key) { throw new UnsupportedOperationException(); }
		public PathResolver() {}
	}
	public DataOutput() {}
}
