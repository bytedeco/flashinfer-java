package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:115 (class). */
public final class XQAKernelRuntimeHasher implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAKernelRuntimeHasher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long key();
}
