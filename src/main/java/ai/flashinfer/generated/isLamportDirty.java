package ai.flashinfer.generated;

/** Generated from comm/trtllm_mnnvl_allreduce.cuh:465 (function). */
public final class isLamportDirty implements ai.flashinfer.NativeMappable {
    private final long address;
    public isLamportDirty(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/trtllm_mnnvl_allreduce.cuh:465 */
    public static native void comm_trtllm_mnnvl_allreduce_isLamportDirty();
}
