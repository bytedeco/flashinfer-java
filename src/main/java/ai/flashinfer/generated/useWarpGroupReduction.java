package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:122 (function). */
public final class useWarpGroupReduction implements ai.flashinfer.NativeMappable {
    private final long address;
    public useWarpGroupReduction(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:122 */
    public static native void comm_trtllm_mnnvl_allreduce_useWarpGroupReduction();
}
