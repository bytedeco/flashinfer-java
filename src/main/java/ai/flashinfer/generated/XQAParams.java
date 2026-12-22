package ai.flashinfer.generated;

/** Generated from trtllm/fmha/decoder_params.h:19 (class). */
public final class XQAParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public XQAParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from trtllm/fmha/decoder_params.h. */
    public native long generation_input_length();
    /** Mapped field from trtllm/fmha/decoder_params.h. */
    public native long tokens_per_block();
    /** Mapped field from trtllm/fmha/decoder_params.h. */
    public native long max_blocks_per_sequence();
    /** Mapped field from trtllm/fmha/decoder_params.h. */
    public native long multi_block_mode();
}
