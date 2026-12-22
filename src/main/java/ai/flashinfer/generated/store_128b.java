package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:182 (function). */
public final class store_128b implements ai.flashinfer.NativeMappable {
    private final long address;
    public store_128b(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:182 */
    public static native void permuted_smem_store_128b();
}
