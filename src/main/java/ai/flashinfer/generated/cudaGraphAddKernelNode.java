package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:144 (function). */
public final class cudaGraphAddKernelNode implements ai.flashinfer.NativeMappable {
    private final long address;
    public cudaGraphAddKernelNode(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:144 */
    public static native void fused_moe_da_moe_cudaGraphAddKernelNode();
}
