package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:187 (function). */
public final class nextWorkspacePtrWithAlignment implements ai.flashinfer.NativeMappable {
    private final long address;
    public nextWorkspacePtrWithAlignment(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:187 */
    public static native void trtllm_fmha_decoder_impl_common_nextWorkspacePtrWithAlignment();
}
