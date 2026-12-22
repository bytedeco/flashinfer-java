package ai.flashinfer.generated;

/** Generated from mma.cuh:183 (function). */
public final class stmatrix_m8n8x4 implements ai.flashinfer.NativeMappable {
    private final long address;
    public stmatrix_m8n8x4(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:183 */
    public static native void mma_stmatrix_m8n8x4();
    /** permuted_smem.cuh:141 */
    public static native void permuted_smem_stmatrix_m8n8x4();
}
