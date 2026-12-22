package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:207 (function). */
public final class makeTmaShapeStrideQ implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeTmaShapeStrideQ(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:207 */
    public static native void trtllm_fmha_kernelParams_makeTmaShapeStrideQ();
}
