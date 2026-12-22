package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2188 (function). */
public final class compute_sfm_v implements ai.flashinfer.NativeMappable {
    private final long address;
    public compute_sfm_v(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2188 */
    public static native void attention_prefill_compute_sfm_v();
}
