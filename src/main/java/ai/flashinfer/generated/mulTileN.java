package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:176 (function). */
public final class mulTileN implements ai.flashinfer.NativeMappable {
    private final long address;
    public mulTileN(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:176 */
    public static native void trtllm_fused_moe_RoutingKernel_mulTileN();
}
