package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:1350 (function). */
public final class k_smem_inplace_apply_rotary implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_smem_inplace_apply_rotary(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:1350 */
    public static native void attention_prefill_k_smem_inplace_apply_rotary();
}
