package ai.flashinfer.generated;

/** Generated from norm.cuh:179 (function). */
public final class RMSNormQuantKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public RMSNormQuantKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:179 */
    public static native void norm_RMSNormQuantKernel();
}
