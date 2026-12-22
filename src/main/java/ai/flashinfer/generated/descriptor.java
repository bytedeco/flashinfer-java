package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:79 (function). */
public final class descriptor implements ai.flashinfer.NativeMappable {
    private final long address;
    public descriptor(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:79 */
    public static native void gemm_bmm_fp8_descriptor();
    /** gemm/bmm_fp8.cuh:80 */
    public static native void gemm_bmm_fp8_descriptor_2();
}
