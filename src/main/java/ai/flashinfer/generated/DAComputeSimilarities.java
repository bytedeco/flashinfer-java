package ai.flashinfer.generated;

/** Generated from fused_moe/da_moe.cuh:626 (function). */
public final class DAComputeSimilarities implements ai.flashinfer.NativeMappable {
    private final long address;
    public DAComputeSimilarities(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fused_moe/da_moe.cuh:626 */
    public static native void fused_moe_da_moe_DAComputeSimilarities();
}
