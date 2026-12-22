package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:105 (function). */
public final class advance_offset_by_row implements ai.flashinfer.NativeMappable {
    private final long address;
    public advance_offset_by_row(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:105 */
    public static native void permuted_smem_advance_offset_by_row();
}
