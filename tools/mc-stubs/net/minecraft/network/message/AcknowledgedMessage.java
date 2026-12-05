package net.minecraft.network.message;

public record AcknowledgedMessage(MessageSignatureData signature, boolean pending) {
	public AcknowledgedMessage unmarkAsPending() { throw new UnsupportedOperationException(); }
}
