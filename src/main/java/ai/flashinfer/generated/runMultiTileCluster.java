package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.h:278 (function). */
public final class runMultiTileCluster implements ai.flashinfer.NativeMappable {
    private final long address;
    public runMultiTileCluster(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.h:278 */
    public static native void trtllm_fused_moe_RoutingKernel_runMultiTileCluster();
}
