package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:209 (function). */
public final class getPackedLamportInit implements ai.flashinfer.NativeMappable {
    private final long address;
    public getPackedLamportInit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:209 */
    public static native void comm_trtllm_mnnvl_allreduce_getPackedLamportInit();
}
