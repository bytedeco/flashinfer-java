package ai.flashinfer.generated;

/** Generated from gemm/cutlass_gemm_configs.h:469 (class). */
public final class Sm100TileCluster implements ai.flashinfer.NativeMappable {
    private final long address;
    public Sm100TileCluster(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/cutlass_gemm_configs.h. */
    public native long tile();
    /** Mapped field from gemm/cutlass_gemm_configs.h. */
    public native long cluster();
}
