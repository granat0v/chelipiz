package net.minecraft.client.realms.exception.upload;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.text.Text;

public class FailedRealmsUploadException extends RealmsUploadException {
	private Text errorMessage;
	public FailedRealmsUploadException(Text errorMessage) { throw new UnsupportedOperationException(); }
	public FailedRealmsUploadException(String errorMessage) { throw new UnsupportedOperationException(); }
	public Text getStatus() { throw new UnsupportedOperationException(); }
	public FailedRealmsUploadException() {}
}
