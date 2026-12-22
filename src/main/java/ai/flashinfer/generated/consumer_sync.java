package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:204 (function). */
public final class consumer_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public consumer_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:204 */
    public static native void fused_moe_bf16_moe_decode_sm103_consumer_sync();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1623 */
    public static native void fused_moe_bf16_moe_decode_sm103_consumer_sync_2();
}
