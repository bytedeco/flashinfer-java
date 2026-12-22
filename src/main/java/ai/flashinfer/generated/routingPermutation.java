package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernel.cuh:338 (function). */
public final class routingPermutation implements ai.flashinfer.NativeMappable {
    private final long address;
    public routingPermutation(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fused_moe/RoutingKernel.cuh:338 */
    public static native void trtllm_fused_moe_RoutingKernel_routingPermutation();
}
