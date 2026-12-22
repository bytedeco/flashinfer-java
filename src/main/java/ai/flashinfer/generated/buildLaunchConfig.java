package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:636 (function). */
public final class buildLaunchConfig implements ai.flashinfer.NativeMappable {
    private final long address;
    public buildLaunchConfig(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:636 */
    public static native void trtllm_fmha_fmhaKernels_buildLaunchConfig();
}
