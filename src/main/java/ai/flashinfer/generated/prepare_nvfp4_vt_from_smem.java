package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/nvfp4_vt.cuh:56 (function). */
public final class prepare_nvfp4_vt_from_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public prepare_nvfp4_vt_from_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sparse_mla_sm120/compute/nvfp4_vt.cuh:56 */
    public static native void attention_sparse_mla_sm120_compute_nvfp4_vt_prepare_nvfp4_vt_from_smem();
}
