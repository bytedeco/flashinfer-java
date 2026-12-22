package ai.flashinfer.generated;

/** Generated from top_p_renorm_specialized.cuh:146 (function). */
public final class cl_wait implements ai.flashinfer.NativeMappable {
    private final long address;
    public cl_wait(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** top_p_renorm_specialized.cuh:146 */
    public static native void top_p_renorm_specialized_cl_wait();
}
