package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:506 (function). */
public final class accumulatePacked implements ai.flashinfer.NativeMappable {
    private final long address;
    public accumulatePacked(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:506 */
    public static native void comm_trtllm_mnnvl_allreduce_accumulatePacked();
}
