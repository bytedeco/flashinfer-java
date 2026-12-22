package ai.flashinfer.generated;

/** Generated from norm.cuh:875 (function). */
public final class GemmaFusedAddRMSNorm implements ai.flashinfer.NativeMappable {
    private final long address;
    public GemmaFusedAddRMSNorm(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** norm.cuh:875 */
    public static native void norm_GemmaFusedAddRMSNorm();
}
