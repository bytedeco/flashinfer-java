package ai.flashinfer.generated;

/** Generated from gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:99 (function). */
public final class make_sm120_lora_subtile_hook implements ai.flashinfer.NativeMappable {
    private final long address;
    public make_sm120_lora_subtile_hook(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/nvfp4_svdquant_gemm_epilogue_sm120.h:99 */
    public static native void gemm_nvfp4_svdquant_gemm_epilogue_sm120_make_sm120_lora_subtile_hook();
}
