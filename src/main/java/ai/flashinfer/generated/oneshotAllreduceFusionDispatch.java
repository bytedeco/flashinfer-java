package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:1253 (function). */
public final class oneshotAllreduceFusionDispatch implements ai.flashinfer.NativeMappable {
    private final long address;
    public oneshotAllreduceFusionDispatch(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:1253 */
    public static native void comm_trtllm_mnnvl_allreduce_oneshotAllreduceFusionDispatch();
}
