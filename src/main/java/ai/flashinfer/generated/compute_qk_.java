package ai.flashinfer.generated;

/** Generated from attention/mla.cuh:391 (function). */
public final class compute_qk_ implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_qk_(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla.cuh:391 */
    public static native void attention_mla_compute_qk_();
}
