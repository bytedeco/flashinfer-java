package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1229 (function). */
public final class prev_flag implements ai.flashinfer.NativeMappable {
    private final long address;
    public prev_flag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1229 */
    public static native void comm_trtllm_allreduce_fusion_prev_flag();
}
