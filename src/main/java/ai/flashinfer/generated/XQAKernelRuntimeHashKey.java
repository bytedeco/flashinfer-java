package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:91 (class). */
public final class XQAKernelRuntimeHashKey implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAKernelRuntimeHashKey(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long kv_data_type();
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long paged_kv_cache();
    /** Mapped field from trtllm/fmha/decoder_impl_common.h. */
    public native long multi_query_tokens();
}
