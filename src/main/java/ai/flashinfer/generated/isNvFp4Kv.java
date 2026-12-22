package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaKernels.cuh:256 (function). */
public final class isNvFp4Kv implements ai.flashinfer.NativeMappable {
    private final long address;
    public isNvFp4Kv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaKernels.cuh:256 */
    public static native void trtllm_fmha_fmhaKernels_isNvFp4Kv();
}
