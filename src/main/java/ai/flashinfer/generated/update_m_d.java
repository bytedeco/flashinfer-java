package ai.flashinfer.generated;

/** Generated from attention/variant_helper.cuh:60 (function). */
public final class update_m_d implements ai.flashinfer.NativeMappable {
    private final long address;
    public update_m_d(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/variant_helper.cuh:60 */
    public static native void attention_variant_helper_update_m_d();
}
