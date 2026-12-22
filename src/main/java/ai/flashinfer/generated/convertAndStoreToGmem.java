package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelUtils.h:80 (function). */
public final class convertAndStoreToGmem implements ai.flashinfer.NativeMappable {
    private final long address;
    public convertAndStoreToGmem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelUtils.h:80 */
    public static native void trtllm_fmha_kernelUtils_convertAndStoreToGmem();
    /** trtllm/fmha/kernelUtils.h:85 */
    public static native void trtllm_fmha_kernelUtils_convertAndStoreToGmem_2();
}
