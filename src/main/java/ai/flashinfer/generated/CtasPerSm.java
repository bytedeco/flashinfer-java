package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:856 (function). */
public final class CtasPerSm implements ai.flashinfer.NativeMappable {
    private final long address;
    public CtasPerSm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:856 */
    public static native void attention_qsa_sparse_paged_CtasPerSm();
}
