package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_collective_sm100.h:790 (function). */
public final class partition_accumulator_shape implements ai.flashinfer.NativeMappable {
    private final long address;
    public partition_accumulator_shape(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_collective_sm100.h:790 */
    public static native void gemm_nvfp4_svdquant_gemm_collective_sm100_partition_accumulator_shape();
}
