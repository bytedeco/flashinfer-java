package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:673 (function). */
public final class setKernelParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public setKernelParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:673 */
    public static native void trtllm_fmha_kernelParams_setKernelParams();
    /** trtllm/fused_moe/RoutingKernel.h:265 */
    public static native void trtllm_fused_moe_RoutingKernel_setKernelParams();
    /** trtllm/fused_moe/RoutingKernel.h:331 */
    public static native void trtllm_fused_moe_RoutingKernel_setKernelParams_2();
    /** trtllm/fused_moe/RoutingKernel.h:376 */
    public static native void trtllm_fused_moe_RoutingKernel_setKernelParams_3();
    /** trtllm/fused_moe/RoutingKernel.h:457 */
    public static native void trtllm_fused_moe_RoutingKernel_setKernelParams_4();
    /** trtllm/fused_moe/DevKernel.h:298 */
    public static native void trtllm_fused_moe_DevKernel_setKernelParams();
    /** trtllm/fused_moe/DevKernel.h:363 */
    public static native void trtllm_fused_moe_DevKernel_setKernelParams_2();
    /** trtllm/fused_moe/DevKernel.h:425 */
    public static native void trtllm_fused_moe_DevKernel_setKernelParams_3();
    /** trtllm/fused_moe/DevKernel.h:523 */
    public static native void trtllm_fused_moe_DevKernel_setKernelParams_4();
}
