package ai.flashinfer.generated;

/** Generated from gemm/svdquant_sm120_prefix_route.h:40 (function). */
public final class k3_row_of implements ai.flashinfer.NativeMappable {
    private final long address;
    public k3_row_of(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** gemm/svdquant_sm120_prefix_route.h:40 */
    public static native void gemm_svdquant_sm120_prefix_route_k3_row_of();
}
