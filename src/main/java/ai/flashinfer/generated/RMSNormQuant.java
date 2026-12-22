package ai.flashinfer.generated;

/** Generated from norm.cuh:267 (function). */
public final class RMSNormQuant implements ai.flashinfer.NativeMappable {
    private final long address;
    public RMSNormQuant(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:267 */
    public static native void norm_RMSNormQuant();
}
