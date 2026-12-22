package ai.flashinfer.generated;

/** Generated from comm/ulysses_lowp.cuh:107 (function). */
public final class warpReduceMax implements ai.flashinfer.NativeMappable {
    private final long address;
    public warpReduceMax(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/ulysses_lowp.cuh:107 */
    public static native void comm_ulysses_lowp_warpReduceMax();
    /** trtllm/common/reduceKernelUtils.cuh:109 */
    public static native void trtllm_common_reduceKernelUtils_warpReduceMax();
    /** mamba/common.cuh:77 */
    public static native void mamba_common_warpReduceMax();
}
