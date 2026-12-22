package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelParams.h:491 (function). */
public final class makeTmaShapeStrideKvSf implements ai.flashinfer.NativeMappable {
    private final long address;
    public makeTmaShapeStrideKvSf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelParams.h:491 */
    public static native void trtllm_fmha_kernelParams_makeTmaShapeStrideKvSf();
}
