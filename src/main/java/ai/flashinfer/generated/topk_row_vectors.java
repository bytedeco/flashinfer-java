package ai.flashinfer.generated;

/** Generated from comm/moe_alltoall_sentinel.cuh:99 (function). */
public final class topk_row_vectors implements ai.flashinfer.NativeMappable {
    private final long address;
    public topk_row_vectors(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** comm/moe_alltoall_sentinel.cuh:99 */
    public static native void comm_moe_alltoall_sentinel_topk_row_vectors();
}
