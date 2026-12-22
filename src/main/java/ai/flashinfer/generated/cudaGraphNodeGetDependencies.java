package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:205 (function). */
public final class cudaGraphNodeGetDependencies implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaGraphNodeGetDependencies(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:205 */
    public static native void fused_moe_da_moe_cudaGraphNodeGetDependencies();
    /** fused_moe/da_moe.cuh:207 */
    public static native void fused_moe_da_moe_cudaGraphNodeGetDependencies_2();
}
