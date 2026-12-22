package ai.flashinfer.generated;

/** Generated from trtllm/fmha/fmhaRunner.cuh:66 (function). */
public final class isSupported implements ai.flashinfer.NativeMappable {
    private final long address;
    public isSupported(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** trtllm/fmha/fmhaRunner.cuh:66 */
    public static native void trtllm_fmha_fmhaRunner_isSupported();
}
