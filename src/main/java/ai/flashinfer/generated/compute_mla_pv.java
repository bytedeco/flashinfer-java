package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:510 (function). */
public final class compute_mla_pv implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_mla_pv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:510 */
    public static native void attention_mla_hopper_compute_mla_pv();
    /** attention/mla.cuh:620 */
    public static native void attention_mla_compute_mla_pv();
}
