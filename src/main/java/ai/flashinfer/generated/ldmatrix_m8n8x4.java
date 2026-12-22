package ai.flashinfer.generated;

/** Generated from mma.cuh:69 (function). */
public final class ldmatrix_m8n8x4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix_m8n8x4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:69 */
    public static native void mma_ldmatrix_m8n8x4();
    /** permuted_smem.cuh:126 */
    public static native void permuted_smem_ldmatrix_m8n8x4();
}
