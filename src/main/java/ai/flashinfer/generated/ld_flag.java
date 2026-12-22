package ai.flashinfer.generated;

/** Generated from comm/trtllm_allreduce_fusion.cuh:1221 (function). */
public final class ld_flag implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_flag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_allreduce_fusion.cuh:1221 */
    public static native void comm_trtllm_allreduce_fusion_ld_flag();
}
