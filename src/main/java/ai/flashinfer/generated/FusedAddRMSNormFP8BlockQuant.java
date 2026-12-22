package ai.flashinfer.generated;

/** Generated from norm.cuh:804 (function). */
public final class FusedAddRMSNormFP8BlockQuant implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNormFP8BlockQuant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:804 */
    public static native void norm_FusedAddRMSNormFP8BlockQuant();
}
