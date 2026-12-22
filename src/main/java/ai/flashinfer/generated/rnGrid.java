package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:2028 (function). */
public final class rnGrid implements ai.flashinfer.NativeMappable {
    private final long address;
    public rnGrid(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:2028 */
    public static native void comm_trtllm_mnnvl_allreduce_rnGrid();
}
