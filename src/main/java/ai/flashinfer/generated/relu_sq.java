package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:59 (function). */
public final class relu_sq implements ai.flashinfer.NativeMappable {
    private final long address;
    public relu_sq(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:59 */
    public static native void colonels_fused_moe_helpers_relu_sq();
    /** colonels/fused_moe_activation.cuh:18 */
    public static native void colonels_fused_moe_activation_relu_sq();
}
