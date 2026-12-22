package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:155 (function). */
public final class mulLog2 implements ai.flashinfer.NativeMappable {
    private final long address;
    public mulLog2(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:155 */
    public static native void trtllm_fused_moe_RoutingKernel_mulLog2();
}
