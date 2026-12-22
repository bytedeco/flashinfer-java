package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:115 (function). */
public final class get_num_warps_q implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_warps_q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:115 */
    public static native void attention_prefill_get_num_warps_q();
}
