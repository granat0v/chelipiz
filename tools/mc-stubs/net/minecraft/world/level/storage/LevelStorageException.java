package net.minecraft.world.level.storage;

import net.minecraft.text.Text;

public class LevelStorageException extends RuntimeException {
	private Text messageText;
	public LevelStorageException(Text messageText) { throw new UnsupportedOperationException(); }
	public Text getMessageText() { throw new UnsupportedOperationException(); }
	public LevelStorageException() {}
}
