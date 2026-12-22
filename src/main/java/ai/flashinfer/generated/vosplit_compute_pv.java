package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:2597 (function). */
public final class vosplit_compute_pv implements ai.flashinfer.NativeMappable {
    private final long address;
    public vosplit_compute_pv(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:2597 */
    public static native void attention_prefill_vosplit_compute_pv();
    /** attention/prefill.cuh:3351 */
    public static native void attention_prefill_vosplit_compute_pv_2();
    /** attention/prefill.cuh:4007 */
    public static native void attention_prefill_vosplit_compute_pv_3();
}
