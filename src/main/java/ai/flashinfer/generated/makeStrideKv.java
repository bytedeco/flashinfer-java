package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:385 (function). */
public final class makeStrideKv implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeStrideKv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:385 */
    public static native void trtllm_fmha_kernelParams_makeStrideKv();
}
