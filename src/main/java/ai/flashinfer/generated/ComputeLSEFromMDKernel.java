package ai.flashinfer.generated;

/** Generated from trtllm/fmha/lse.cuh:31 (function). */
public final class ComputeLSEFromMDKernel implements ai.flashinfer.NativeMappable {
    private final long address;
    public ComputeLSEFromMDKernel(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/lse.cuh:31 */
    public static native void trtllm_fmha_lse_ComputeLSEFromMDKernel();
}
