package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelUtils.h:121 (function). */
public final class convertToFloatAndAccumulate implements ai.flashinfer.NativeMappable {
    private final long address;
    public convertToFloatAndAccumulate(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelUtils.h:121 */
    public static native void trtllm_fmha_kernelUtils_convertToFloatAndAccumulate();
}
