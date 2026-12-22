package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:1412 (function). */
public final class encode_bf16_weight_map implements ai.flashinfer.NativeMappable {
    private final long address;
    public encode_bf16_weight_map(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:1412 */
    public static native void colonels_fused_moe_helpers_encode_bf16_weight_map();
}
