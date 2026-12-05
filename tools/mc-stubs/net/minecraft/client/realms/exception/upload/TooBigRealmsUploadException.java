package net.minecraft.client.realms.exception.upload;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.SizeUnit;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.text.Text;

public class TooBigRealmsUploadException extends RealmsUploadException {
	public long maxSizeInBytes;
	public TooBigRealmsUploadException(long maxSizeInBytes) { throw new UnsupportedOperationException(); }
	public Text[] getStatusTexts() { throw new UnsupportedOperationException(); }
	public TooBigRealmsUploadException() {}
}
