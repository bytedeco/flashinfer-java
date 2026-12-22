package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_impl_common.h:112 (function). */
public final class buildXQALaunchParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public buildXQALaunchParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/decoder_impl_common.h:112 */
    public static native void trtllm_fmha_decoder_impl_common_buildXQALaunchParams();
}
