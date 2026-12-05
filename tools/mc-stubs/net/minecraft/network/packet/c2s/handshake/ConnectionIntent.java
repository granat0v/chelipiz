package net.minecraft.network.packet.c2s.handshake;

public enum ConnectionIntent {
	STATUS, LOGIN, TRANSFER;
	private static int STATUS_ID;
	private static int LOGIN_ID;
	private static int TRANSFER_ID;
	public static ConnectionIntent byId(int id) { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
}
