package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:270 (function). */
public final class k_sf_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_sf_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:270 */
    public static native void attention_prefill_k_sf_smem_ptr();
}
