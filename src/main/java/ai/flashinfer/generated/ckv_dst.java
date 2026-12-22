package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:332 (function). */
public final class ckv_dst implements ai.flashinfer.NativeMappable {
    private final long address;
    public ckv_dst(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:332 */
    public static native void attention_mla_ckv_dst();
}
