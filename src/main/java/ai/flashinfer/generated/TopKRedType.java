package ai.flashinfer.generated;

/** Generated from trtllm/fused_moe/RoutingKernelTopK.cuh:38 (class). */
public final class TopKRedType implements ai.flashinfer.NativeMappable {
    private final long address;
    public TopKRedType(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long compVal();
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long compactTmp();
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long maxHi();
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long maxLo();
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long result();
    /** Mapped field from trtllm/fused_moe/RoutingKernelTopK.cuh. */
    public native long result_2();
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:72 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_TopKRedType();
    /** trtllm/fused_moe/RoutingKernelTopK.cuh:74 */
    public static native void trtllm_fused_moe_RoutingKernelTopK_TopKRedType_2();
}
