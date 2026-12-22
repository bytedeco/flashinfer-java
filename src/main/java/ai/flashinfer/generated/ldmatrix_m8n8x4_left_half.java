package ai.flashinfer.generated;

/** Generated from mma.cuh:88 (function). */
public final class ldmatrix_m8n8x4_left_half implements ai.flashinfer.NativeMappable {
    private final long address;
    public ldmatrix_m8n8x4_left_half(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** mma.cuh:88 */
    public static native void mma_ldmatrix_m8n8x4_left_half();
    /** permuted_smem.cuh:131 */
    public static native void permuted_smem_ldmatrix_m8n8x4_left_half();
}
