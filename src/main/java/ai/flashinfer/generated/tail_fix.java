package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:195 (function). */
public final class tail_fix implements ai.flashinfer.NativeMappable {
    private final long address;
    public tail_fix(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:195 */
    public static native void top_p_renorm_specialized_tail_fix();
}
