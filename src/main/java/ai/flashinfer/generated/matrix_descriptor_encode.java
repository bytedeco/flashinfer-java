package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:237 (function). */
public final class matrix_descriptor_encode implements ai.flashinfer.NativeMappable {
    private final long address;
    public matrix_descriptor_encode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:237 */
    public static native void attention_hopper_matrix_descriptor_encode();
    /** colonels/fused_moe_helpers.cuh:61 */
    public static native void colonels_fused_moe_helpers_matrix_descriptor_encode();
}
