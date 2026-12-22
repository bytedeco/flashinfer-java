package ai.flashinfer.generated;

/** Generated from cp_async.cuh:173 (function). */
public final class pred_load implements ai.flashinfer.NativeMappable {
    private final long address;
    public pred_load(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cp_async.cuh:173 */
    public static native void cp_async_pred_load();
}
