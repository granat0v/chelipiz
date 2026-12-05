package org.spongepowered.asm.mixin.injection.callback;

public class CallbackInfoReturnable<R> extends CallbackInfo {
    private R returnValue;

    public CallbackInfoReturnable(String name, boolean cancellable) { super(name, cancellable); }

    public CallbackInfoReturnable(String name, boolean cancellable, R returnValue) {
        super(name, cancellable);
        this.returnValue = returnValue;
    }

    public void setReturnValue(R returnValue) {
        if (!isCancellable()) throw new IllegalStateException("Callback is not cancellable");
        this.returnValue = returnValue;
        cancel();
    }

    public R getReturnValue() { return this.returnValue; }
}
