package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:217 (function). */
public final class invalid_work_tile implements ai.flashinfer.NativeMappable {
    private final long address;
    public invalid_work_tile(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/kernel/scheduler.h:217 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_scheduler_invalid_work_tile();
    /** gemm/tgv_gemm.cuh:153 */
    public static native void gemm_tgv_gemm_invalid_work_tile();
}
