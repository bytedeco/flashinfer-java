package ai.flashinfer.generated;

/** Generated from norm.cuh:711 (function). */
public final class FusedAddRMSNormFP8BlockQuantKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public FusedAddRMSNormFP8BlockQuantKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:711 */
    public static native void norm_FusedAddRMSNormFP8BlockQuantKernel();
}
