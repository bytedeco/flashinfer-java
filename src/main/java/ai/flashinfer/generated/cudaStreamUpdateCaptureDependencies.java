package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:184 (function). */
public final class cudaStreamUpdateCaptureDependencies implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaStreamUpdateCaptureDependencies(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:184 */
    public static native void fused_moe_da_moe_cudaStreamUpdateCaptureDependencies();
}
