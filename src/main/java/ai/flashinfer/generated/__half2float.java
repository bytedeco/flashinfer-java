package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:138 (function). */
public final class __half2float implements ai.flashinfer.NativeMappable {
    private final long address;
    public __half2float(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:138 */
    public static native void comm_ulysses_lowp___half2float();
    /** comm/trtllm_mnnvl_allreduce.cuh:160 */
    public static native void comm_trtllm_mnnvl_allreduce___half2float();
    /** attention/sparse_mla_sm120/compute/nvfp4_quantization.cuh:67 */
    public static native void attention_sparse_mla_sm120_compute_nvfp4_quantization___half2float();
    /** mamba/conversion.cuh:28 */
    public static native void mamba_conversion___half2float();
    /** page.cuh:279 */
    public static native void page___half2float();
}
