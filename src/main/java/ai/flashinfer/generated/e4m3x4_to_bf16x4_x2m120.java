package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:318 (function). */
public final class e4m3x4_to_bf16x4_x2m120 implements ai.flashinfer.NativeMappable {
    private final long address;
    public e4m3x4_to_bf16x4_x2m120(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:318 */
    public static native void attention_qsa_sparse_paged_e4m3x4_to_bf16x4_x2m120();
}
