package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:30 (function). */
public final class getMultiProcessorCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public getMultiProcessorCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:30 */
    public static native void trtllm_fmha_decoder_impl_common_getMultiProcessorCount();
    /** trtllm/common/cudaUtils.h:299 */
    public static native void trtllm_common_cudaUtils_getMultiProcessorCount();
}
