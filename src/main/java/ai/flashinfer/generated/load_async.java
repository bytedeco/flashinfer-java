package ai.flashinfer.generated;

/** Generated from colonels/fused_moe_helpers.cuh:957 (function). */
public final class load_async implements ai.flashinfer.NativeMappable {
    private final long address;
    public load_async(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** colonels/fused_moe_helpers.cuh:957 */
    public static native void colonels_fused_moe_helpers_load_async();
}
