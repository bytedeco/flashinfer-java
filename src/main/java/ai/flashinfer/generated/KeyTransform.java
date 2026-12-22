package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:37 (function). */
public final class KeyTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public KeyTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:37 */
    public static native void attention_variant_helper_KeyTransform();
    /** attention/hopper/variant_helper.cuh:33 */
    public static native void attention_hopper_variant_helper_KeyTransform();
}
