package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:420 (function). */
public final class makeTmaShapeStrideKv implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeTmaShapeStrideKv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:420 */
    public static native void trtllm_fmha_kernelParams_makeTmaShapeStrideKv();
}
