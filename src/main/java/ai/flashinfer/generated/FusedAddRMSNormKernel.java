package ai.flashinfer.generated;

/** Generated from norm.cuh:424 (function). */
public final class FusedAddRMSNormKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNormKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:424 */
    public static native void norm_FusedAddRMSNormKernel();
}
