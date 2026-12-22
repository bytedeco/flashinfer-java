package ai.flashinfer.generated;

/** Generated from fused_moe/hash_topk.cuh:59 (function). */
public final class hash_topk_warp_reduce_sum implements ai.flashinfer.NativeMappable {
    private final long address;
    public hash_topk_warp_reduce_sum(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/hash_topk.cuh:59 */
    public static native void fused_moe_hash_topk_hash_topk_warp_reduce_sum();
}
