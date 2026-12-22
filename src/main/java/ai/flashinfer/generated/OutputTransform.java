package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:69 (function). */
public final class OutputTransform implements ai.flashinfer.NativeMappable {
    private final long address;
    public OutputTransform(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:69 */
    public static native void attention_variant_helper_OutputTransform();
}
