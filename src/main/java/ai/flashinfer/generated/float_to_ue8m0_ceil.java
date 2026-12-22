package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:859 (function). */
public final class float_to_ue8m0_ceil implements ai.flashinfer.NativeMappable {
    private final long address;
    public float_to_ue8m0_ceil(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:859 */
    public static native void comm_trtllm_allreduce_fusion_float_to_ue8m0_ceil();
}
