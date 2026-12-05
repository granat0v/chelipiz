package com.google.gson.stream;

public class MalformedJsonException extends Exception implements java.io.Serializable {
    public MalformedJsonException() { super(); }
    public MalformedJsonException(String message) { super(message); }
}
