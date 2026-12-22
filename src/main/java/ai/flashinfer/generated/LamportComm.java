package ai.flashinfer.generated;

/** Generated from comm/trtllm_moe_allreduce_fusion.cuh:718 (class). */
public final class LamportComm implements ai.flashinfer.NativeMappable {
    private final long address;
    public LamportComm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long clear_size();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long flag_value();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long clear_size_2();
    /** Mapped field from comm/trtllm_moe_allreduce_fusion.cuh. */
    public native long flag_value_2();
    /** comm/trtllm_moe_allreduce_fusion.cuh:721 */
    public static native void comm_trtllm_moe_allreduce_fusion_LamportComm();
    /** comm/trtllm_allreduce_fusion.cuh:1125 */
    public static native void comm_trtllm_allreduce_fusion_LamportComm();
}
