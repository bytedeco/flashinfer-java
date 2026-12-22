package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:303 (function). */
public final class v_scale_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public v_scale_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:303 */
    public static native void attention_prefill_v_scale_smem_ptr();
}
