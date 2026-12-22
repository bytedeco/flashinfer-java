package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:361 (function). */
public final class get_fp8_algorithms implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_fp8_algorithms(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:361 */
    public static native void gemm_bmm_fp8_get_fp8_algorithms();
}
