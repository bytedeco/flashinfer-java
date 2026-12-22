package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:169 (function). */
public final class divUpMulLog2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public divUpMulLog2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:169 */
    public static native void trtllm_fused_moe_RoutingKernel_divUpMulLog2();
}
