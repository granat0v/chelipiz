package com.mojang.authlib.exceptions;

public class MinecraftClientException extends Exception implements java.io.Serializable {
    public MinecraftClientException() { super(); }
    public MinecraftClientException(String message) { super(message); }
}
