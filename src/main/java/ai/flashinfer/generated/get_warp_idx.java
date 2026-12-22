package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:537 (function). */
public final class get_warp_idx implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_warp_idx(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:537 */
    public static native void attention_prefill_get_warp_idx();
}
