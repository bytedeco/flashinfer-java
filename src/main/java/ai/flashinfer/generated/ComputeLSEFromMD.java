package ai.flashinfer.generated;

/** Generated from trtllm/fmha/lse.cuh:51 (function). */
public final class ComputeLSEFromMD implements ai.flashinfer.NativeMappable {
    private final long address;
    public ComputeLSEFromMD(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/lse.cuh:51 */
    public static native void trtllm_fmha_lse_ComputeLSEFromMD();
}
