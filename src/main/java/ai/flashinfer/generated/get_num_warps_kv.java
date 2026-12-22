package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:126 (function). */
public final class get_num_warps_kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_num_warps_kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:126 */
    public static native void attention_prefill_get_num_warps_kv();
}
