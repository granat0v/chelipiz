package com.mojang.authlib.yggdrasil;

public class ProfileNotFoundException extends Exception implements java.io.Serializable {
    public ProfileNotFoundException() { super(); }
    public ProfileNotFoundException(String message) { super(message); }
}
