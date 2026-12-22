package ai.flashinfer.generated;

/** Generated from math.cuh:243 (function). */
public final class rsqrt implements ai.flashinfer.NativeMappable {
    private final long address;
    public rsqrt(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:243 */
    public static native void math_rsqrt();
}
