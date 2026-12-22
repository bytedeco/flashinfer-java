package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:184 (function). */
public final class mma_m16n8k16_bf16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mma_m16n8k16_bf16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:184 */
    public static native void attention_qsa_sparse_paged_mma_m16n8k16_bf16();
}
