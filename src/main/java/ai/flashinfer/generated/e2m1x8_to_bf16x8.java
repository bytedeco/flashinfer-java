package ai.flashinfer.generated;

/** Generated from vec_dtypes.cuh:466 (function). */
public final class e2m1x8_to_bf16x8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public e2m1x8_to_bf16x8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** vec_dtypes.cuh:466 */
    public static native void vec_dtypes_e2m1x8_to_bf16x8();
}
