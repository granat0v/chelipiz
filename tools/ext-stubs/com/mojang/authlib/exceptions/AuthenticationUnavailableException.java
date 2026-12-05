package com.mojang.authlib.exceptions;

public class AuthenticationUnavailableException extends Exception implements java.io.Serializable {
    public AuthenticationUnavailableException() { super(); }
    public AuthenticationUnavailableException(String message) { super(message); }
}
