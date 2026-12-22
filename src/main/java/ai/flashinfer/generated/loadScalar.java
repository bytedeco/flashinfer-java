package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:132 (function). */
public final class loadScalar implements ai.flashinfer.NativeMappable {
    private final long address;
    public loadScalar(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:132 */
    public static native void trtllm_fused_moe_RoutingKernel_loadScalar();
}
