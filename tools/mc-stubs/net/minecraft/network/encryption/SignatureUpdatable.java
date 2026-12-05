package net.minecraft.network.encryption;

import java.security.SignatureException;

public interface SignatureUpdatable {
	void update(SignatureUpdatable.SignatureUpdater updater) throws SignatureException;
	interface SignatureUpdater {
		void update(byte[] data) throws SignatureException;
	}
}
