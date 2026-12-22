package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:111 (function). */
public final class wait_all_stores implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_all_stores(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:111 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_output_writer_wait_all_stores();
}
