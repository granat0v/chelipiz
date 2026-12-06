package net.minecraft.network.message;
import java.util.Map;

public interface SignedCommandArguments {
	public static final SignedCommandArguments EMPTY = null;
	SignedMessage getMessage(String argumentName);
	record Impl(Map<String, SignedMessage> arguments) implements SignedCommandArguments {
		public SignedMessage getMessage(String argumentName) { throw new UnsupportedOperationException(); }
	}
}
