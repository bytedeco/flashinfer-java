package ai.flashinfer.generated;

/** Generated from fused_moe/hash_topk.cuh:158 (function). */
public final class LaunchHashTopK implements ai.flashinfer.NativeMappable {
    private final long address;
    public LaunchHashTopK(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/hash_topk.cuh:158 */
    public static native void fused_moe_hash_topk_LaunchHashTopK();
}
