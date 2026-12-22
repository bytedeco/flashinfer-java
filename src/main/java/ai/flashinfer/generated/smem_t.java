package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:60 (class). */
public final class smem_t implements ai.flashinfer.NativeMappable {
    private final long address;
    public smem_t(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:64 */
    public static native void permuted_smem_smem_t();
    /** permuted_smem.cuh:65 */
    public static native void permuted_smem_smem_t_2();
}
