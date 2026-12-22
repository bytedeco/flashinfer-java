package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:1070 (function). */
public final class flag implements ai.flashinfer.NativeMappable {
    private final long address;
    public flag(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:1070 */
    public static native void comm_trtllm_mnnvl_allreduce_flag();
    /** comm/trtllm_mnnvl_allreduce.cuh:1506 */
    public static native void comm_trtllm_mnnvl_allreduce_flag_2();
    /** comm/trtllm_mnnvl_allreduce.cuh:1599 */
    public static native void comm_trtllm_mnnvl_allreduce_flag_3();
}
