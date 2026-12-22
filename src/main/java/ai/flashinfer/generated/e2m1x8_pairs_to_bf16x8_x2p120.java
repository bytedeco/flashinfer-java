package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:302 (function). */
public final class e2m1x8_pairs_to_bf16x8_x2p120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public e2m1x8_pairs_to_bf16x8_x2p120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:302 */
    public static native void attention_qsa_sparse_paged_e2m1x8_pairs_to_bf16x8_x2p120();
}
