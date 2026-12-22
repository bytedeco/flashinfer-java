package ai.flashinfer.generated;

/** Generated from fp16.h:25 (function). */
public final class fp16_ieee_from_fp32_value implements ai.flashinfer.NativeMappable {
    private final long address;
    public fp16_ieee_from_fp32_value(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** fp16.h:25 */
    public static native void fp16_fp16_ieee_from_fp32_value();
}
