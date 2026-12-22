package ai.flashinfer.generated;

/** Generated from attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh:244 (class). */
public final class Section implements ai.flashinfer.NativeMappable {
    private final long address;
    public Section(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh. */
    public native long stride();
    /** Mapped field from attention/sparse_mla_sm120/kernels/fp8_decode/decode.cuh. */
    public native long extra();
}
