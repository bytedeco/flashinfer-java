package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:287 (function). */
public final class clearDirtyLamportBuf implements ai.flashinfer.NativeMappable {
    private final long address;
    public clearDirtyLamportBuf(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:287 */
    public static native void comm_trtllm_mnnvl_allreduce_clearDirtyLamportBuf();
}
