package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:4159 (function). */
public final class vosplit_compute_pv_fp8 implements ai.flashinfer.NativeMappable {
    private final long address;
    public vosplit_compute_pv_fp8(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:4159 */
    public static native void attention_prefill_vosplit_compute_pv_fp8();
}
