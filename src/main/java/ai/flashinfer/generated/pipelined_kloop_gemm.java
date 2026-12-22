package ai.flashinfer.generated;

/** Generated from mamba/kernel_checkpointing_ssu_common.cuh:1605 (function). */
public final class pipelined_kloop_gemm implements ai.flashinfer.NativeMappable {
    private final long address;
    public pipelined_kloop_gemm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mamba/kernel_checkpointing_ssu_common.cuh:1605 */
    public static native void mamba_kernel_checkpointing_ssu_common_pipelined_kloop_gemm();
}
