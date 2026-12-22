package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:506 (function). */
public final class pack_bytes implements ai.flashinfer.NativeMappable {
    private final long address;
    public pack_bytes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_moe_allreduce_fusion.cuh:506 */
    public static native void comm_trtllm_moe_allreduce_fusion_pack_bytes();
    /** comm/trtllm_allreduce_fusion.cuh:675 */
    public static native void comm_trtllm_allreduce_fusion_pack_bytes();
}
