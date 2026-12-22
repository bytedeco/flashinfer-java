package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:519 (function). */
public final class get_warp_idx_q implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_warp_idx_q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:519 */
    public static native void attention_prefill_get_warp_idx_q();
}
