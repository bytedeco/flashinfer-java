package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:168 (function). */
public final class appendOversizedSmemLaunchAttr implements ai.flashinfer.NativeMappable {
    private final long address;
    public appendOversizedSmemLaunchAttr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:168 */
    public static native void trtllm_fmha_fmhaKernels_appendOversizedSmemLaunchAttr();
}
