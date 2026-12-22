package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:331 (function). */
public final class ckv_src implements ai.flashinfer.NativeMappable {
    private final long address;
    public ckv_src(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:331 */
    public static native void attention_mla_ckv_src();
}
