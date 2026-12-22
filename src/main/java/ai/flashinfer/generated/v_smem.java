package ai.flashinfer.generated;

/** Generated from attention/prefill.cuh:4024 (function). */
public final class v_smem implements ai.flashinfer.NativeMappable {
    private final long address;
    public v_smem(long address) { this.address = address; }
    @Override public long address() { return address; }
    /** attention/prefill.cuh:4024 */
    public static native void attention_prefill_v_smem();
    /** attention/prefill.cuh:4178 */
    public static native void attention_prefill_v_smem_2();
}
