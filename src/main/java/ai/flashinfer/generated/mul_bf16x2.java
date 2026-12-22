package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:158 (function). */
public final class mul_bf16x2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mul_bf16x2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:158 */
    public static native void attention_qsa_sparse_paged_mul_bf16x2();
}
