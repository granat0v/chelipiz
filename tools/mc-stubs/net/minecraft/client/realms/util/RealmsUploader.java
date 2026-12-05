package net.minecraft.client.realms.util;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.client.realms.FileUpload;
import net.minecraft.client.realms.RealmsClient;
import net.minecraft.client.realms.dto.RealmsSlot;
import net.minecraft.client.realms.dto.UploadInfo;
import net.minecraft.client.realms.exception.RealmsServiceException;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.client.realms.exception.RetryCallException;
import net.minecraft.client.realms.exception.upload.CancelledRealmsUploadException;
import net.minecraft.client.realms.exception.upload.CloseFailureRealmsUploadException;
import net.minecraft.client.realms.exception.upload.FailedRealmsUploadException;
import net.minecraft.client.session.Session;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.File;
import java.nio.file.Path;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class RealmsUploader {
	private static Logger LOGGER;
	public static int MAX_ATTEMPTS;
	private RealmsClient client;
	private Path directory;
	private RealmsSlot options;
	private Session session;
	private long worldId;
	private UploadProgressTracker progressTracker;
	private boolean cancelled;
	private CompletableFuture<?> upload;
	public RealmsUploader(Path directory, RealmsSlot options, Session session, long worldId, UploadProgressTracker progressTracker) { throw new UnsupportedOperationException(); }
	public CompletableFuture<?> upload() { throw new UnsupportedOperationException(); }
	public void cancel() { throw new UnsupportedOperationException(); }
	private UploadInfo uploadSync() throws RealmsServiceException, InterruptedException { throw new UnsupportedOperationException(); }
	public RealmsUploader() {}
}
