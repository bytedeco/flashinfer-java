package ai.flashinfer.generated;

/** Generated from attention/qsa_sparse_paged.cuh:169 (function). */
public final class sigmoid implements ai.flashinfer.NativeMappable {
    private final long address;
    public sigmoid(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/qsa_sparse_paged.cuh:169 */
    public static native void attention_qsa_sparse_paged_sigmoid();
    /** trtllm/fused_moe/RoutingCustomPolicy.cuh:557 */
    public static native void trtllm_fused_moe_RoutingCustomPolicy_sigmoid();
}
