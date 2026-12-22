package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:107 (function). */
public final class cudaGraphAddNode implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaGraphAddNode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:107 */
    public static native void fused_moe_da_moe_cudaGraphAddNode();
}
