package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:274 (function). */
public final class producer_exit implements ai.flashinfer.NativeMappable {
    private final long address;
    public producer_exit(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:274 */
    public static native void fused_moe_bf16_moe_decode_sm103_producer_exit();
}
