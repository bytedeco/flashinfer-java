package ai.flashinfer.generated;

/** Generated from fused_moe/bf16_moe_decode_sm103.cuh:271 (function). */
public final class consumers_done_with_device_state implements ai.flashinfer.NativeMappable {
    private final long address;
    public consumers_done_with_device_state(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/bf16_moe_decode_sm103.cuh:271 */
    public static native void fused_moe_bf16_moe_decode_sm103_consumers_done_with_device_state();
}
