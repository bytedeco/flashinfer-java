package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:104 (function). */
public final class head_fix implements ai.flashinfer.NativeMappable {
    private final long address;
    public head_fix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:104 */
    public static native void top_p_renorm_specialized_head_fix();
}
