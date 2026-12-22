package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:663 (function). */
public final class setNonPortableClusterIfNeeded implements ai.flashinfer.NativeMappable {
    private final long address;
    public setNonPortableClusterIfNeeded(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:663 */
    public static native void trtllm_fmha_fmhaKernels_setNonPortableClusterIfNeeded();
}
