package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:413 (function). */
public final class reduceTopKPrefiltered implements ai.flashinfer.NativeMappable {
    private final long address;
    public reduceTopKPrefiltered(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:413 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_reduceTopKPrefiltered();
}
