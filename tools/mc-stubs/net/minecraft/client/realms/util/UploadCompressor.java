package net.minecraft.client.realms.util;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.upload.CancelledRealmsUploadException;
import net.minecraft.client.realms.exception.upload.TooBigRealmsUploadException;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.compress.archivers.tar.TarArchiveOutputStream;
import java.io.*;
import java.nio.file.Path;
import java.util.function.BooleanSupplier;
import java.util.zip.GZIPOutputStream;

public class UploadCompressor {
	private static long MAX_SIZE;
	private static String WORLD_FOLDER_NAME;
	private BooleanSupplier cancellationSupplier;
	private Path directory;
	public static File compress(Path directory, BooleanSupplier cancellationSupplier) throws IOException { throw new UnsupportedOperationException(); }
	public UploadCompressor(Path directory, BooleanSupplier cancellationSupplier) { throw new UnsupportedOperationException(); }
	private File run() throws IOException { throw new UnsupportedOperationException(); }
	private void compress(TarArchiveOutputStream stream, Path directory, String prefix, boolean root) throws IOException { throw new UnsupportedOperationException(); }
	private void validateSize(long size) { throw new UnsupportedOperationException(); }
	public UploadCompressor() {}
}
