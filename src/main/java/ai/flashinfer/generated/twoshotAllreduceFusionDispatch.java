package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:1799 (function). */
public final class twoshotAllreduceFusionDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public twoshotAllreduceFusionDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:1799 */
    public static native void comm_trtllm_mnnvl_allreduce_twoshotAllreduceFusionDispatch();
}
