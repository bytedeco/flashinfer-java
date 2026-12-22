package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/compute/scale_mma.cuh:35 (class). */
public final class Fp8WeightQuad implements ai.flashinfer.NativeMappable {
    private final long address;
    public Fp8WeightQuad(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/compute/scale_mma.cuh. */
    public native long h0_e0();
    /** Mapped field from attention/sparse_mla_sm120/compute/scale_mma.cuh. */
    public native long h0_e1();
    /** Mapped field from attention/sparse_mla_sm120/compute/scale_mma.cuh. */
    public native long h1_e0();
    /** Mapped field from attention/sparse_mla_sm120/compute/scale_mma.cuh. */
    public native long h1_e1();
}
