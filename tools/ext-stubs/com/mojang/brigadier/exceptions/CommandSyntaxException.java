package com.mojang.brigadier.exceptions;

public class CommandSyntaxException extends Exception implements java.io.Serializable {
    public CommandSyntaxException() { super(); }
    public CommandSyntaxException(String message) { super(message); }
}
