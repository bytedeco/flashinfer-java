package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:688 (function). */
public final class fp32_pair_to_e2m1 implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp32_pair_to_e2m1(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:688 */
    public static native void comm_trtllm_allreduce_fusion_fp32_pair_to_e2m1();
}
