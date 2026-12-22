package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:181 (function). */
public final class SetCaptureDependencies implements ai.flashinfer.NativeMappable {
    private final long address;
    public SetCaptureDependencies(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:181 */
    public static native void fused_moe_da_moe_SetCaptureDependencies();
}
