package ai.flashinfer.generated;

/** Generated from trtllm/common/reduceKernelUtils.cuh:370 (function). */
public final class clamp_inf_for_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public clamp_inf_for_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/common/reduceKernelUtils.cuh:370 */
    public static native void trtllm_common_reduceKernelUtils_clamp_inf_for_half();
    /** trtllm/common/reduceKernelUtils.cuh:375 */
    public static native void trtllm_common_reduceKernelUtils_clamp_inf_for_half_2();
}
