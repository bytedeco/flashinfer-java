package ai.flashinfer.generated;

/** Generated from cp_async.cuh:99 (function). */
public final class pred_load_128b implements ai.flashinfer.NativeMappable {
    private final long address;
    public pred_load_128b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** cp_async.cuh:99 */
    public static native void cp_async_pred_load_128b();
}
