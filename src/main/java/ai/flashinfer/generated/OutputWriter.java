package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:27 (class). */
public final class OutputWriter implements ai.flashinfer.NativeMappable {
    private final long address;
    public OutputWriter(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh. */
    public native long gmem_tiled_copy_O();
}
