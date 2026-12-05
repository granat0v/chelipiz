package net.minecraft.data;

import com.google.common.hash.HashCode;
import net.minecraft.util.path.PathUtil;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public interface DataWriter {
	public static final DataWriter UNCACHED = null;
	void write(Path path, byte[] data, HashCode hashCode) throws IOException;
}
