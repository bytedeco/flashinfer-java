package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:227 (function). */
public final class gather_nvfp4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public gather_nvfp4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:227 */
    public static native void attention_qsa_sparse_paged_gather_nvfp4();
}
