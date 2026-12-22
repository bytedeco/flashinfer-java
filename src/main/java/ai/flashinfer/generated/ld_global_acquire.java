package ai.flashinfer.generated;

/** Generated from vec_dtypes.cuh:46 (function). */
public final class ld_global_acquire implements ai.flashinfer.NativeMappable {
    private final long address;
    public ld_global_acquire(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** vec_dtypes.cuh:46 */
    public static native void vec_dtypes_ld_global_acquire();
}
