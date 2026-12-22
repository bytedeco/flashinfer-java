package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:311 (function). */
public final class p_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public p_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:311 */
    public static native void attention_prefill_p_smem_ptr();
}
