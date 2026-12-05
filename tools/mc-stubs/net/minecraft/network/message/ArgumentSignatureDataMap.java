package net.minecraft.network.message;

import net.minecraft.command.argument.SignedArgumentList;
import net.minecraft.network.PacketByteBuf;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record ArgumentSignatureDataMap(List<ArgumentSignatureDataMap.Entry> entries) {
	public static ArgumentSignatureDataMap EMPTY;
	private static int MAX_ARGUMENTS;
	private static int MAX_ARGUMENT_NAME_LENGTH;
	public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static ArgumentSignatureDataMap sign(SignedArgumentList<?> arguments, ArgumentSignatureDataMap.ArgumentSigner signer) { throw new UnsupportedOperationException(); }
	public interface ArgumentSigner {
		MessageSignatureData sign(String value);
	}
	public record Entry(String name, MessageSignatureData signature) {
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	}
}
