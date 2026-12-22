package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:376 (function). */
public final class clearPackedBuf implements ai.flashinfer.NativeMappable {
    private final long address;
    public clearPackedBuf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:376 */
    public static native void comm_trtllm_mnnvl_allreduce_clearPackedBuf();
}
