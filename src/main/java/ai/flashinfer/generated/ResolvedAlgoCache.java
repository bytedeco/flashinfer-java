package ai.flashinfer.generated;

/** Generated from gemm/bmm_fp8.cuh:253 (class). */
public final class ResolvedAlgoCache implements ai.flashinfer.NativeMappable {
    private final long address;
    public ResolvedAlgoCache(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/bmm_fp8.cuh. */
    public native long key();
}
