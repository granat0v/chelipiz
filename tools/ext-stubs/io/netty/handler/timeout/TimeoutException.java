package io.netty.handler.timeout;

public class TimeoutException extends Exception implements java.io.Serializable {
    public TimeoutException() { super(); }
    public TimeoutException(String message) { super(message); }
}
