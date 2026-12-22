package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:188 (function). */
public final class divUpMulTileN implements ai.flashinfer.NativeMappable {
    private final long address;
    public divUpMulTileN(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:188 */
    public static native void trtllm_fused_moe_RoutingKernel_divUpMulTileN();
}
