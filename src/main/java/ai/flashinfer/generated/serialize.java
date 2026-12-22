package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:158 (function). */
public final class serialize implements ai.flashinfer.NativeMappable {
    private final long address;
    public serialize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:158 */
    public static native void trtllm_fmha_decoder_impl_common_serialize();
}
