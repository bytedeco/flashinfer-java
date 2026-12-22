package ai.flashinfer.generated;

/** Generated from gemm/cutlass_gemm_configs.h:311 (function). */
public final class get_cluster_shape implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_cluster_shape(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/cutlass_gemm_configs.h:311 */
    public static native void gemm_cutlass_gemm_configs_get_cluster_shape();
}
