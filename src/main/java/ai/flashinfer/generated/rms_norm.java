package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:776 (function). */
public final class rms_norm implements ai.flashinfer.NativeMappable {
    private final long address;
    public rms_norm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:776 */
    public static native void comm_trtllm_moe_allreduce_fusion_rms_norm();
    /** comm/trtllm_allreduce.cuh:371 */
    public static native void comm_trtllm_allreduce_rms_norm();
    /** comm/trtllm_allreduce_fusion.cuh:1426 */
    public static native void comm_trtllm_allreduce_fusion_rms_norm();
}
