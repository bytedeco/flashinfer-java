package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:138 (class). */
public final class XQAKernelFullHashKey implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAKernelFullHashKey(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long load_key();
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long runtime_key();
}
