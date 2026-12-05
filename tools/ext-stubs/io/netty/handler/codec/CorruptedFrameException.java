package io.netty.handler.codec;

public class CorruptedFrameException extends Exception implements java.io.Serializable {
    public CorruptedFrameException() { super(); }
    public CorruptedFrameException(String message) { super(message); }
}
