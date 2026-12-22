package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/mega.cuh:18 (function). */
public final class row implements ai.flashinfer.NativeMappable {
    private final long address;
    public row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/mega.cuh:18 */
    public static native void attention_sparse_mla_sm120_compute_mega_row();
}
