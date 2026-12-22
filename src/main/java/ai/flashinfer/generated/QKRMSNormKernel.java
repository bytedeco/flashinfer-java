package ai.flashinfer.generated;

/** Generated from norm.cuh:301 (function). */
public final class QKRMSNormKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public QKRMSNormKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:301 */
    public static native void norm_QKRMSNormKernel();
}
