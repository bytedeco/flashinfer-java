package ai.flashinfer.generated;

/** Generated from math.cuh:90 (function). */
public final class exp2_fma_poly implements ai.flashinfer.NativeMappable {
    private final long address;
    public exp2_fma_poly(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:90 */
    public static native void math_exp2_fma_poly();
}
