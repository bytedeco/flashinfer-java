package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:397 (function). */
public final class bmm_fp8_run_with_descriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public bmm_fp8_run_with_descriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:397 */
    public static native void gemm_bmm_fp8_bmm_fp8_run_with_descriptor();
}
