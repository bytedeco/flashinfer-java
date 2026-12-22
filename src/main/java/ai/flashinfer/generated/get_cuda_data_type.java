package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:132 (function). */
public final class get_cuda_data_type implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_cuda_data_type(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/bmm_fp8.cuh:132 */
    public static native void gemm_bmm_fp8_get_cuda_data_type();
}
