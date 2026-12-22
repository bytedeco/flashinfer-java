package ai.flashinfer.generated;

/** Generated from attention/hopper/variants.cuh:54 (function). */
public final class get_q_scale implements ai.flashinfer.NativeMappable {
    private final long address;
    public get_q_scale(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/variants.cuh:54 */
    public static native void attention_hopper_variants_get_q_scale();
}
