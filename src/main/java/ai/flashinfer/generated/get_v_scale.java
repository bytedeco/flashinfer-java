package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:92 (function). */
public final class get_v_scale implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_v_scale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:92 */
    public static native void attention_variant_helper_get_v_scale();
    /** attention/hopper/variants.cuh:44 */
    public static native void attention_hopper_variants_get_v_scale();
}
