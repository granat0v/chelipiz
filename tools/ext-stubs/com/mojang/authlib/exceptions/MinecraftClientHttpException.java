package com.mojang.authlib.exceptions;

public class MinecraftClientHttpException extends Exception implements java.io.Serializable {
    public MinecraftClientHttpException() { super(); }
    public MinecraftClientHttpException(String message) { super(message); }
}
