package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:355 (function). */
public final class makeShapeKv implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeShapeKv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:355 */
    public static native void trtllm_fmha_kernelParams_makeShapeKv();
}
