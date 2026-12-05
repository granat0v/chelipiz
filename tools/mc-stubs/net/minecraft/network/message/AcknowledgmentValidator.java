package net.minecraft.network.message;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import org.jspecify.annotations.Nullable;

public class AcknowledgmentValidator {
	private int size;
	private ObjectList<AcknowledgedMessage> messages;
	private MessageSignatureData lastSignature;
	public AcknowledgmentValidator(int size) { throw new UnsupportedOperationException(); }
	public void addPending(MessageSignatureData signature) { throw new UnsupportedOperationException(); }
	public int getMessageCount() { throw new UnsupportedOperationException(); }
	public void removeUntil(int index) throws ValidationException { throw new UnsupportedOperationException(); }
	public LastSeenMessageList validate(LastSeenMessageList.Acknowledgment acknowledgment) throws ValidationException { throw new UnsupportedOperationException(); }
	public static class ValidationException extends Exception {
		public ValidationException(String message) { throw new UnsupportedOperationException(); }
		public ValidationException() {}
	}
	public AcknowledgmentValidator() {}
}
