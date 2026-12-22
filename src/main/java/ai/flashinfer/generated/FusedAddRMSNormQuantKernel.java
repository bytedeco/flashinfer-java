package ai.flashinfer.generated;

/** Generated from norm.cuh:558 (function). */
public final class FusedAddRMSNormQuantKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNormQuantKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:558 */
    public static native void norm_FusedAddRMSNormQuantKernel();
}
