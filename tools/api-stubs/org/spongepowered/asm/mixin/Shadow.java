package org.spongepowered.asm.mixin;
import java.lang.annotation.*;
 
public @interface Shadow {
    String prefix() default "shadow$";
    boolean remap() default true;
    String[] aliases() default {};
}
