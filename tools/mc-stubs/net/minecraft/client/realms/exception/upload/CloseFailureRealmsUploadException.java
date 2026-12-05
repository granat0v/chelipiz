package net.minecraft.client.realms.exception.upload;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.realms.exception.RealmsUploadException;
import net.minecraft.text.Text;

public class CloseFailureRealmsUploadException extends RealmsUploadException {
	public Text getStatus() { throw new UnsupportedOperationException(); }
}
