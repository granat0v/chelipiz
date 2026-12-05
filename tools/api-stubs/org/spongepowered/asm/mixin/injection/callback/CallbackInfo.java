package org.spongepowered.asm.mixin.injection.callback;
public class CallbackInfo {
    private final String id;
    private final boolean cancellable;
    private boolean cancelled;
    public CallbackInfo(String name, boolean cancellable) {
        this.id = name;
        this.cancellable = cancellable;
    }
    public final String getId() { return this.id; }
    public final boolean isCancellable() { return this.cancellable; }
    public final boolean isCancelled() { return this.cancelled; }
    public void cancel() {
        if (!this.cancellable) throw new IllegalStateException("Callback is not cancellable");
        this.cancelled = true;
    }
    @Override public String toString() { return "CallbackInfo(" + this.id + ")"; }
}
