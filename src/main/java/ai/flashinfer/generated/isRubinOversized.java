package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:148 (function). */
public final class isRubinOversized implements ai.flashinfer.NativeMappable {
    private final long address;
    public isRubinOversized(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:148 */
    public static native void trtllm_fmha_fmhaKernels_isRubinOversized();
}
