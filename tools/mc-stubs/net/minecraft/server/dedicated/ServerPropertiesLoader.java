package net.minecraft.server.dedicated;

import java.nio.file.Path;
import java.util.function.UnaryOperator;

public class ServerPropertiesLoader {
	private Path path;
	private ServerPropertiesHandler propertiesHandler;
	public ServerPropertiesLoader(Path path) { throw new UnsupportedOperationException(); }
	public ServerPropertiesHandler getPropertiesHandler() { throw new UnsupportedOperationException(); }
	public void store() { throw new UnsupportedOperationException(); }
	public ServerPropertiesLoader apply(UnaryOperator<ServerPropertiesHandler> applier) { throw new UnsupportedOperationException(); }
	public ServerPropertiesLoader() {}
}
