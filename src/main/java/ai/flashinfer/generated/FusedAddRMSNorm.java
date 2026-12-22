package ai.flashinfer.generated;

/** Generated from norm.cuh:521 (function). */
public final class FusedAddRMSNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:521 */
    public static native void norm_FusedAddRMSNorm();
}
