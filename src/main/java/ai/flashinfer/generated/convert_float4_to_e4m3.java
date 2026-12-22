package ai.flashinfer.generated;

/** Generated from trtllm/fmha/kernelUtils.h:43 (function). */
public final class convert_float4_to_e4m3 implements ai.flashinfer.NativeMappable {
    private final long address;
    public convert_float4_to_e4m3(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/kernelUtils.h:43 */
    public static native void trtllm_fmha_kernelUtils_convert_float4_to_e4m3();
}
