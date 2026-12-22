package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunner.cuh:62 (function). */
public final class smVersion implements ai.flashinfer.NativeMappable {
    private final long address;
    public smVersion(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunner.cuh:62 */
    public static native void trtllm_fmha_fmhaRunner_smVersion();
}
