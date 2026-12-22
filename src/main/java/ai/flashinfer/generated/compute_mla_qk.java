package ai.flashinfer.generated;

/** Generated from attention/mla_hopper.cuh:440 (function). */
public final class compute_mla_qk implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_mla_qk(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/mla_hopper.cuh:440 */
    public static native void attention_mla_hopper_compute_mla_qk();
    /** attention/mla.cuh:581 */
    public static native void attention_mla_compute_mla_qk();
}
