package ai.flashinfer.generated;

/** Generated from gemm/cutlass_gemm_configs.h:245 (function). */
public final class get_tile_shape_name implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_tile_shape_name(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/cutlass_gemm_configs.h:245 */
    public static native void gemm_cutlass_gemm_configs_get_tile_shape_name();
}
