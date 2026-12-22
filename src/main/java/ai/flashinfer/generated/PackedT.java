package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:218 (function). */
public final class PackedT implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackedT(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:218 */
    public static native void comm_trtllm_mnnvl_allreduce_PackedT();
}
