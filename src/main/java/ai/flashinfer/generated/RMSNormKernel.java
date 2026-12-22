package ai.flashinfer.generated;

/** Generated from norm.cuh:63 (function). */
public final class RMSNormKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public RMSNormKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:63 */
    public static native void norm_RMSNormKernel();
}
