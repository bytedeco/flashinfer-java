package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/runner.h:530 (class). */
public final class MoEConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public MoEConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long gemm1Config();
    /** Mapped field from trtllm/fused_moe/runner.h. */
    public native long gemm2Config();
}
