package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:162 (function). */
public final class divUpLog2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public divUpLog2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:162 */
    public static native void trtllm_fused_moe_RoutingKernel_divUpLog2();
}
