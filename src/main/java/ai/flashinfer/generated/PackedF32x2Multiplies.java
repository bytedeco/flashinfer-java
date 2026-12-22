package ai.flashinfer.generated;

/** Generated from gemm/fp4_gemm_epilogue_sm103.h:23 (class). */
public final class PackedF32x2Multiplies implements ai.flashinfer.NativeMappable {
    private final long address;
    public PackedF32x2Multiplies(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** Mapped field from gemm/fp4_gemm_epilogue_sm103.h. */
    public native long values();
}
