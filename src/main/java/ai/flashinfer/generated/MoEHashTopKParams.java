package ai.flashinfer.generated;

/** Generated from fused_moe/hash_topk.cuh:71 (class). */
public final class MoEHashTopKParams implements ai.flashinfer.NativeMappable {
    private final long address;
    public MoEHashTopKParams(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from fused_moe/hash_topk.cuh. */
    public native long num_tokens();
    /** Mapped field from fused_moe/hash_topk.cuh. */
    public native long topk();
    /** Mapped field from fused_moe/hash_topk.cuh. */
    public native long num_routed_experts();
    /** Mapped field from fused_moe/hash_topk.cuh. */
    public native long num_shared_experts();
    /** Mapped field from fused_moe/hash_topk.cuh. */
    public native long routed_scaling_factor();
}
