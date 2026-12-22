package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:46 (function). */
public final class get_permuted_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_permuted_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:46 */
    public static native void permuted_smem_get_permuted_offset();
    /** permuted_smem.cuh:74 */
    public static native void permuted_smem_get_permuted_offset_2();
}
