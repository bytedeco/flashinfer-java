package ai.flashinfer.generated;

/** Generated from math.cuh:253 (function). */
public final class tanh implements ai.flashinfer.NativeMappable {
    private final long address;
    public tanh(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** math.cuh:253 */
    public static native void math_tanh();
    /** math.cuh:263 */
    public static native void math_tanh_2();
    /** math.cuh:274 */
    public static native void math_tanh_3();
}
