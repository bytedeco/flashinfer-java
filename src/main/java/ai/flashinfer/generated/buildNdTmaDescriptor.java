package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:568 (function). */
public final class buildNdTmaDescriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public buildNdTmaDescriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:568 */
    public static native void trtllm_fmha_kernelParams_buildNdTmaDescriptor();
}
