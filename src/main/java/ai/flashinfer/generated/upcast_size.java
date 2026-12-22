package ai.flashinfer.generated;

/** Generated from permuted_smem.cuh:42 (function). */
public final class upcast_size implements ai.flashinfer.NativeMappable {
    private final long address;
    public upcast_size(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** permuted_smem.cuh:42 */
    public static native void permuted_smem_upcast_size();
}
