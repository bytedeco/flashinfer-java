package ai.flashinfer.generated;

/** Generated from norm.cuh:144 (function). */
public final class RMSNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public RMSNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:144 */
    public static native void norm_RMSNorm();
}
