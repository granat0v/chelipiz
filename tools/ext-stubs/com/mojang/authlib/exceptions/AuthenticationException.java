package com.mojang.authlib.exceptions;

public class AuthenticationException extends Exception implements java.io.Serializable {
    public AuthenticationException() { super(); }
    public AuthenticationException(String message) { super(message); }
}
