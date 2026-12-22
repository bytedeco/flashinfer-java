package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:275 (function). */
public final class maxTokensMultiTileCluster implements ai.flashinfer.NativeMappable {
    private final long address;
    public maxTokensMultiTileCluster(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.h:275 */
    public static native void trtllm_fused_moe_RoutingKernel_maxTokensMultiTileCluster();
}
