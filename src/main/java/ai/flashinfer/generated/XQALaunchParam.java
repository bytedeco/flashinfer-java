package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:60 (class). */
public final class XQALaunchParam implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQALaunchParam(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long num_k_heads();
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long kvCacheParams();
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long batch_size();
}
