package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:294 (function). */
public final class store_topk_words implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_topk_words(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:294 */
    public static native void comm_moe_alltoall_sentinel_store_topk_words();
}
