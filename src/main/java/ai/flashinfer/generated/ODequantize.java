package ai.flashinfer.generated;

/** Generated from attention/hopper/variants.cuh:156 (function). */
public final class ODequantize implements ai.flashinfer.NativeMappable {
    private final long address;
    public ODequantize(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/hopper/variants.cuh:156 */
    public static native void attention_hopper_variants_ODequantize();
}
