package ai.flashinfer.generated;

/** Generated from math.cuh:221 (function). */
public final class shfl_xor_sync implements ai.flashinfer.NativeMappable {
    private final long address;
    public shfl_xor_sync(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:221 */
    public static native void math_shfl_xor_sync();
    /** math.cuh:235 */
    public static native void math_shfl_xor_sync_2();
}
