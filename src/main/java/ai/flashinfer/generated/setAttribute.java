package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:94 (function). */
public final class setAttribute implements ai.flashinfer.NativeMappable {
    private final long address;
    public setAttribute(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:94 */
    public static native void gemm_bmm_fp8_setAttribute();
    /** gemm/bmm_fp8.cuh:111 */
    public static native void gemm_bmm_fp8_setAttribute_2();
    /** gemm/bmm_fp8.cuh:126 */
    public static native void gemm_bmm_fp8_setAttribute_3();
}
