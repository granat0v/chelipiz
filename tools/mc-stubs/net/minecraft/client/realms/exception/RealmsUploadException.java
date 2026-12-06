package net.minecraft.client.realms.exception;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
public abstract class RealmsUploadException extends RuntimeException {
	public Text getStatus() { throw new UnsupportedOperationException(); }
	public Text [] getStatusTexts() { throw new UnsupportedOperationException(); }
}
