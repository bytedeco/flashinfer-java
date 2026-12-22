package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:60 (function). */
public final class isFamilySpecificSMPair implements ai.flashinfer.NativeMappable {
    private final long address;
    public isFamilySpecificSMPair(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:60 */
    public static native void trtllm_fmha_fmhaKernels_isFamilySpecificSMPair();
}
