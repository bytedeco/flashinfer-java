package ai.flashinfer.generated;

/** Generated from gemm/group_gemm.cuh:45 (function). */
public final class CutlassSegmentGEMMRun implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassSegmentGEMMRun(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm.cuh:45 */
    public static native void gemm_group_gemm_CutlassSegmentGEMMRun();
}
