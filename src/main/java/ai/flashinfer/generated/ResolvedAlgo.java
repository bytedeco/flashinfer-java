package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:202 (class). */
public final class ResolvedAlgo implements ai.flashinfer.NativeMappable {
    private final long address;
    public ResolvedAlgo(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long algo();
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long from_descriptor();
}
