package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:156 (function). */
public final class getSerializationSize implements ai.flashinfer.NativeMappable {
    private final long address;
    public getSerializationSize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:156 */
    public static native void trtllm_fmha_decoder_impl_common_getSerializationSize();
}
