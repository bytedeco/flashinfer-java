package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelUtils.h:31 (function). */
public final class convert_float2_to_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_float2_to_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelUtils.h:31 */
    public static native void trtllm_fmha_kernelUtils_convert_float2_to_half();
}
