package ai.flashinfer.generated;

/** Generated from fused_moe/hash_topk.cuh:50 (function). */
public final class act_sqrt_softplus implements ai.flashinfer.NativeMappable {
    private final long address;
    public act_sqrt_softplus(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/hash_topk.cuh:50 */
    public static native void fused_moe_hash_topk_act_sqrt_softplus();
}
