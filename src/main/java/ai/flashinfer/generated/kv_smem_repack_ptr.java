package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:286 (function). */
public final class kv_smem_repack_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public kv_smem_repack_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:286 */
    public static native void attention_prefill_kv_smem_repack_ptr();
}
