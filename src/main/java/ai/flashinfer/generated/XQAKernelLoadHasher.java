package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:82 (class). */
public final class XQAKernelLoadHasher implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAKernelLoadHasher(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long key();
    /** trtllm/fmha/decoder_impl_common.h:167 */
    public static native void trtllm_fmha_decoder_impl_common_XQAKernelLoadHasher();
}
