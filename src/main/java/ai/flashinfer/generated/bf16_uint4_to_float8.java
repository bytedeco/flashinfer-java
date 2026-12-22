package ai.flashinfer.generated;

/** Generated from gemm/dsv3_router_gemm.cuh:32 (function). */
public final class bf16_uint4_to_float8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public bf16_uint4_to_float8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/dsv3_router_gemm.cuh:32 */
    public static native void gemm_dsv3_router_gemm_bf16_uint4_to_float8();
}
