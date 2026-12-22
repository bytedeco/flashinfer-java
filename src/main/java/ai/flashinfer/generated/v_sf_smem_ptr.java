package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:278 (function). */
public final class v_sf_smem_ptr implements ai.flashinfer.NativeMappable {
    private final long address;
    public v_sf_smem_ptr(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:278 */
    public static native void attention_prefill_v_sf_smem_ptr();
}
