package net.minecraft.client.realms.exception.upload;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.text.Text;

public class CancelledRealmsUploadException extends RealmsUploadException {
	private static Text STATUS_TEXT;
	public Text getStatus() { throw new UnsupportedOperationException(); }
}
