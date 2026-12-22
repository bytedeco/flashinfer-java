package ai.flashinfer.generated;

/** Generated from attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:113 (function). */
public final class store_zero implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_zero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue/output_writer.cuh:113 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_output_writer_store_zero();
    /** attention/sm120/nvfp4_attention_sm120/compute/epilogue.cuh:179 */
    public static native void attention_sm120_nvfp4_attention_sm120_compute_epilogue_store_zero();
    /** attention/hopper/quantization/epilogue.cuh:170 */
    public static native void attention_hopper_quantization_epilogue_store_zero();
    /** attention/hopper/epilogue.cuh:211 */
    public static native void attention_hopper_epilogue_store_zero();
}
