package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:201 (function). */
public final class cand_add implements ai.flashinfer.NativeMappable {
    private final long address;
    public cand_add(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:201 */
    public static native void top_p_renorm_specialized_cand_add();
}
