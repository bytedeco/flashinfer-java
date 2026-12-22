package ai.flashinfer.generated;

/** Generated from gemm/gemm_groupwise_sm100.cuh:161 (function). */
public final class sizes implements ai.flashinfer.NativeMappable {
    private final long address;
    public sizes(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/gemm_groupwise_sm100.cuh:161 */
    public static native void gemm_gemm_groupwise_sm100_sizes();
}
