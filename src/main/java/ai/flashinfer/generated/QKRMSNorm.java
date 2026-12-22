package ai.flashinfer.generated;

/** Generated from norm.cuh:380 (function). */
public final class QKRMSNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public QKRMSNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:380 */
    public static native void norm_QKRMSNorm();
}
