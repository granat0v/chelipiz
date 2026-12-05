package net.minecraft.nbt;

import net.minecraft.nbt.scanner.NbtScanner;
import java.io.DataInput;
import java.io.IOException;

public interface NbtType<T> {
	T read(DataInput input, NbtSizeTracker tracker) throws IOException;
	NbtScanner.Result doAccept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException;
	default void accept(DataInput input, NbtScanner visitor, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	void skip(DataInput input, int count, NbtSizeTracker tracker) throws IOException;
	void skip(DataInput input, NbtSizeTracker tracker) throws IOException;
	String getCrashReportName();
	String getCommandFeedbackName();
	static NbtType<NbtEnd> createInvalid(int type) { throw new UnsupportedOperationException(); }
	interface OfFixedSize<T> extends NbtType<T> {
		int getSizeInBytes();
		default void skip(DataInput input, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
		default void skip(DataInput input, int count, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	}
	interface OfVariableSize<T> extends NbtType<T> {
		default void skip(DataInput input, int count, NbtSizeTracker tracker) throws IOException { throw new UnsupportedOperationException(); }
	}
}
