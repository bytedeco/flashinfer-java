package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:1671 (function). */
public final class Get implements ai.flashinfer.NativeMappable {
    private final long address;
    public Get(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:1671 */
    public static native void trtllm_fmha_fmhaKernels_Get();
}
