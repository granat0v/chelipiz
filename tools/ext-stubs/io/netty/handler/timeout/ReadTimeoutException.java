package io.netty.handler.timeout;

public class ReadTimeoutException extends Exception implements java.io.Serializable {
    public ReadTimeoutException() { super(); }
    public ReadTimeoutException(String message) { super(message); }
}
