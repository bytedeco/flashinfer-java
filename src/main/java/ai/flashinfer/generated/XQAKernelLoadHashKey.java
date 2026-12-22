package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:73 (class). */
public final class XQAKernelLoadHashKey implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAKernelLoadHashKey(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long data_type();
}
