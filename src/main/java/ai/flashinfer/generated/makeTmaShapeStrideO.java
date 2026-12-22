package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:307 (function). */
public final class makeTmaShapeStrideO implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeTmaShapeStrideO(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:307 */
    public static native void trtllm_fmha_kernelParams_makeTmaShapeStrideO();
}
