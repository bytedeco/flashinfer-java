package ai.flashinfer.generated;

/** Generated from norm.cuh:840 (function). */
public final class GemmaRMSNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public GemmaRMSNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:840 */
    public static native void norm_GemmaRMSNorm();
}
