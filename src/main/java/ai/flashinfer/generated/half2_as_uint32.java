package ai.flashinfer.generated;

/** Generated from math.cuh:46 (function). */
public final class half2_as_uint32 implements ai.flashinfer.NativeMappable {
    private final long address;
    public half2_as_uint32(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:46 */
    public static native void math_half2_as_uint32();
}
