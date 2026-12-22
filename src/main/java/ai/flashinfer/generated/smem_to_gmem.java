package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:78 (function). */
public final class smem_to_gmem implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_to_gmem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:78 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_output_writer_smem_to_gmem();
}
