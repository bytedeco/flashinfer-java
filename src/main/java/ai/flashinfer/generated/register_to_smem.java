package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:55 (function). */
public final class register_to_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public register_to_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:55 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_output_writer_register_to_smem();
}
