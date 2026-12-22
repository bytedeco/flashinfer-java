package ai.flashinfer.generated;

/** Generated from attention/hopper.cuh:225 (function). */
public final class get_swizzle_offset implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_swizzle_offset(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper.cuh:225 */
    public static native void attention_hopper_get_swizzle_offset();
}
