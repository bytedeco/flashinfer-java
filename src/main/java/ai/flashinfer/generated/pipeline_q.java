package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:875 (function). */
public final class pipeline_q implements ai.flashinfer.NativeMappable {
    private final long address;
    public pipeline_q(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:875 */
    public static native void attention_mla_hopper_pipeline_q();
    /** attention/sm120/nvfp4_attention_sm120/kernel/attention_kernel.h:136 */
    public static native void attention_sm120_nvfp4_attention_sm120_kernel_attention_kernel_pipeline_q();
}
