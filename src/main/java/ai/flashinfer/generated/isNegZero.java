package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:198 (function). */
public final class isNegZero implements ai.flashinfer.NativeMappable {
    private final long address;
    public isNegZero(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:198 */
    public static native void comm_trtllm_mnnvl_allreduce_isNegZero();
}
