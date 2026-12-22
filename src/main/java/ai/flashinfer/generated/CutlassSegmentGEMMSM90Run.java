package ai.flashinfer.generated;

/** Generated from gemm/group_gemm_sm90.cuh:50 (function). */
public final class CutlassSegmentGEMMSM90Run implements ai.flashinfer.NativeMappable {
    private final long address;
    public CutlassSegmentGEMMSM90Run(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/group_gemm_sm90.cuh:50 */
    public static native void gemm_group_gemm_sm90_CutlassSegmentGEMMSM90Run();
}
