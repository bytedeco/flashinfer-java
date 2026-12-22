package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:214 (function). */
public final class computeMultiBlockCount implements ai.flashinfer.NativeMappable {
    private final long address;
    public computeMultiBlockCount(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:214 */
    public static native void trtllm_fmha_decoder_impl_common_computeMultiBlockCount();
}
