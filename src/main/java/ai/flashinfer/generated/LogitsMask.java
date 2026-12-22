package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:52 (function). */
public final class LogitsMask implements ai.flashinfer.NativeMappable {
    private final long address;
    public LogitsMask(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:52 */
    public static native void attention_variant_helper_LogitsMask();
    /** attention/hopper/variant_helper.cuh:48 */
    public static native void attention_hopper_variant_helper_LogitsMask();
}
