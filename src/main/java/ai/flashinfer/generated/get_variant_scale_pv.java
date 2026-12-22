package ai.flashinfer.generated;

/** Generated from attention/hopper/variants.cuh:74 (function). */
public final class get_variant_scale_pv implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_variant_scale_pv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/variants.cuh:74 */
    public static native void attention_hopper_variants_get_variant_scale_pv();
}
