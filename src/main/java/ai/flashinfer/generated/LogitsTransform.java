package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:44 (function). */
public final class LogitsTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public LogitsTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:44 */
    public static native void attention_variant_helper_LogitsTransform();
    /** attention/hopper/variant_helper.cuh:40 */
    public static native void attention_hopper_variant_helper_LogitsTransform();
}
