package ai.flashinfer.generated;

/** Generated from gemm/tgv_gemm_configs.h:70 (function). */
public final class getTileParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public getTileParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/tgv_gemm_configs.h:70 */
    public static native void gemm_tgv_gemm_configs_getTileParams();
}
