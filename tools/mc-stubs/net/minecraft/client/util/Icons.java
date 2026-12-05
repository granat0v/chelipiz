package net.minecraft.client.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import org.apache.commons.lang3.ArrayUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public enum Icons {
	RELEASE, SNAPSHOT;
	Icons() {}
	private String[] path;
	Icons(String... path) { throw new UnsupportedOperationException(); }
	public List<InputSupplier<InputStream>> getIcons(ResourcePack resourcePack) throws IOException { throw new UnsupportedOperationException(); }
	public InputSupplier<InputStream> getMacIcon(ResourcePack resourcePack) throws IOException { throw new UnsupportedOperationException(); }
	private InputSupplier<InputStream> getIcon(ResourcePack resourcePack, String fileName) throws IOException { throw new UnsupportedOperationException(); }
}
