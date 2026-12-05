package net.minecraft.network;

public enum NetworkPhase {
	HANDSHAKING, PLAY, STATUS, LOGIN, CONFIGURATION;
	NetworkPhase() {}
	private String id;
	NetworkPhase(String id) { throw new UnsupportedOperationException(); }
	public String getId() { throw new UnsupportedOperationException(); }
}
