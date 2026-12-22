package ai.flashinfer.generated;

/** Generated from gemm/cutlass_gemm_configs.h:406 (function). */
public final class getTileConfigAsInt implements ai.flashinfer.NativeMappable {
    private final long address;
    public getTileConfigAsInt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/cutlass_gemm_configs.h:406 */
    public static native void gemm_cutlass_gemm_configs_getTileConfigAsInt();
    /** gemm/tgv_gemm_configs.h:66 */
    public static native void gemm_tgv_gemm_configs_getTileConfigAsInt();
}
