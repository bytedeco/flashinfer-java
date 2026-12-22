package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:31 (function). */
public final class QueryTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public QueryTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:31 */
    public static native void attention_variant_helper_QueryTransform();
    /** attention/hopper/variant_helper.cuh:27 */
    public static native void attention_hopper_variant_helper_QueryTransform();
}
