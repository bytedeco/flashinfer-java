package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2845 (function). */
public final class k_smem_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public k_smem_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2845 */
    public static native void attention_prefill_k_smem_bf16();
    /** attention/prefill.cuh:3604 */
    public static native void attention_prefill_k_smem_bf16_2();
    /** attention/prefill.cuh:4520 */
    public static native void attention_prefill_k_smem_bf16_3();
}
