package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:528 (function). */
public final class get_warp_idx_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_warp_idx_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:528 */
    public static native void attention_prefill_get_warp_idx_kv();
}
