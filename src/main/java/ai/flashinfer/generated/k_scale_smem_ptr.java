package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:295 (function). */
public final class k_scale_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_scale_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:295 */
    public static native void attention_prefill_k_scale_smem_ptr();
}
