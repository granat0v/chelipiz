package org.spongepowered.asm.mixin.injection;
import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
public @interface At {
    String value();
    String target() default "";
    Shift shift() default Shift.NONE;
    int by() default 0;
    int ordinal() default -1;
    int opcode() default -1;
    boolean remap() default true;
    String slice() default "";
    String id() default "";
    String[] args() default {};
    enum Shift { BEFORE, AFTER, NONE }
}
