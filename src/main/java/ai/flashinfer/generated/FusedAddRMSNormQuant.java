package ai.flashinfer.generated;

/** Generated from norm.cuh:662 (function). */
public final class FusedAddRMSNormQuant implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNormQuant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:662 */
    public static native void norm_FusedAddRMSNormQuant();
}
