package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:166 (function). */
public final class broadcast16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public broadcast16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:166 */
    public static native void attention_qsa_sparse_paged_broadcast16();
}
