package org.spongepowered.asm.mixin;
import java.lang.annotation.*;
 
public @interface Overwrite { boolean remap() default true; }
