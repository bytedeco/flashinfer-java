package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:259 (function). */
public final class wait_device_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public wait_device_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:259 */
    public static native void fused_moe_bf16_moe_decode_sm103_wait_device_state();
    /** fused_moe/bf16_moe_decode_sm103.cuh:1572 */
    public static native void fused_moe_bf16_moe_decode_sm103_wait_device_state_2();
}
