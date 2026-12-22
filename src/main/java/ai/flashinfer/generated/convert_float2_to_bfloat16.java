package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelUtils.h:37 (function). */
public final class convert_float2_to_bfloat16 implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_float2_to_bfloat16(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelUtils.h:37 */
    public static native void trtllm_fmha_kernelUtils_convert_float2_to_bfloat16();
}
